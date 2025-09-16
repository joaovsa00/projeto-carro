package br.com.dio.model;

public class Carro {

    private boolean ligado;
    private int marcha;
    private int velocidade;

    public boolean isLigado() {
        return ligado;
    }

    public void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    public int getMarcha() {
        return marcha;
    }

    public void setMarcha(int marcha) {
        this.marcha = marcha;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }

    public void ligarCarro(){
        if (!isLigado()){
            setLigado(true);
            System.out.println("O carro foi ligado");
        }else{
            System.out.println("O carro já está ligado");
        }
    }

    public void desligarCarro(){
        if (isLigado() && getMarcha() == 0){
            setLigado(false);
            System.out.println("O carro foi desligado");
        }else if(!isLigado()){
            System.out.println("O carro já está desligado");
        }
        else{
            System.out.println("O carro deve estar em ponto morto para ser desligado");
        }
    }

    public void acelerar(){
        if (isLigado() && getMarcha() > 0 && getVelocidade() < 120){
            if(getMarcha() == 1 && getVelocidade() >= 0 && getVelocidade() < 20){
                setVelocidade(getVelocidade() + 1);
                System.out.printf("O carro acelerou 1 KM, velocidade atual %s KM\n",getVelocidade());
            }else if(getMarcha() == 2 && getVelocidade() >= 20 && getVelocidade() < 40){
                setVelocidade(getVelocidade() + 1);
                System.out.printf("O carro acelerou 1 KM, velocidade atual %s KM\n",getVelocidade());
            }else if(getMarcha() == 3 && getVelocidade() >= 40 && getVelocidade() < 60){
                setVelocidade(getVelocidade() + 1);
                System.out.printf("O carro acelerou 1 KM, velocidade atual %s KM\n",getVelocidade());
            }else if(getMarcha() == 4 && getVelocidade() >= 60 && getVelocidade() < 80){
                setVelocidade(getVelocidade() + 1);
                System.out.printf("O carro acelerou 1 KM, velocidade atual %s KM\n",getVelocidade());
            }else if(getMarcha() == 5 && getVelocidade() >= 80 && getVelocidade() < 100){
                setVelocidade(getVelocidade() + 1);
                System.out.printf("O carro acelerou 1 KM, velocidade atual %s KM\n",getVelocidade());
            }else if(getMarcha() == 6 && getVelocidade() >= 100){
                setVelocidade(getVelocidade() + 1);
                System.out.printf("O carro acelerou 1 KM, velocidade atual %s KM\n",getVelocidade());
            }else{
                System.out.printf("Velocidade máxima (%s KM/h) permitida para a marcha (%s), troque para a marcha (%s)\n",
                        getVelocidade(),getMarcha(),getMarcha()+1);
            }
        }else if(!isLigado()){
            System.out.println("O carro está deligado, ligue o carro e troque para a primeira marcha");
        }else if(getMarcha() == 0){
            System.out.println("O carro está em ponto morto, troque para a primeira marcha");
        }else{
            System.out.println("O carro já está na velocidade máxima");
        }
    }

    public void desacelerar(){
        if (isLigado() && getMarcha() > 0 && getVelocidade() > 0){
            if(getMarcha() == 6 && getVelocidade() > 100 && getVelocidade() <= 120){
                setVelocidade(getVelocidade() - 1);
                System.out.printf("O carro desacelerou 1 KM, velocidade atual %s KM\n",getVelocidade());
            }else if(getMarcha() == 5 && getVelocidade() > 80 && getVelocidade() <= 100){
                setVelocidade(getVelocidade() - 1);
                System.out.printf("O carro desacelerou 1 KM, velocidade atual %s KM\n",getVelocidade());
            }else if(getMarcha() == 4 && getVelocidade() > 60 && getVelocidade() <= 80){
                setVelocidade(getVelocidade() - 1);
                System.out.printf("O carro desacelerou 1 KM, velocidade atual %s KM\n",getVelocidade());
            }else if(getMarcha() == 3 && getVelocidade() > 40 && getVelocidade() <= 60){
                setVelocidade(getVelocidade() - 1);
                System.out.printf("O carro desacelerou 1 KM, velocidade atual %s KM\n",getVelocidade());
            }else if(getMarcha() == 2 && getVelocidade() > 20 && getVelocidade() <= 40){
                setVelocidade(getVelocidade() - 1);
                System.out.printf("O carro desacelerou 1 KM, velocidade atual %s KM\n",getVelocidade());
            }else if(getMarcha() == 1 && getVelocidade() > 0 && getVelocidade() <= 20){
                setVelocidade(getVelocidade() - 1);
                System.out.printf("O carro desacelerou 1 KM, velocidade atual %s KM\n",getVelocidade());
            }else{
                System.out.printf("Velocidade mínima (%s KM/h) permitida para a marcha (%s), troque para a marcha (%s)\n",
                        getVelocidade(),getMarcha(),getMarcha()-1);
            }
        }else if(!isLigado()){
            System.out.println("O carro está deligado!");
        }else if(getMarcha() == 0){
            System.out.println("O carro está em ponto morto");
        }else{
            System.out.println("O carro está parado");
        }
    }

    public void virar(int direcao){
        if(isLigado() && getVelocidade() > 0 && getVelocidade() <= 40){
            String direcaoTexto = direcao == 1 ? "Esquerda" : "Direita";
            System.out.printf("O carro virou à %s\n",direcaoTexto);
        }else if(!isLigado()){
            System.out.println("O carro está deligado!");
        }else if(getMarcha() == 0){
            System.out.println("O carro está em ponto morto");
        }else if(getVelocidade() == 0){
            System.out.println("O carro está parado");
        }else{
            System.out.println("Velocidade não permitida para mudar de direção");
        }
    }

    public void trocarMarcha(int instrucao){
        if (isLigado()){
            if (instrucao == 1){ // Subir marcha
                if(getMarcha() < 6){
                    subirMarcha();
                }else {
                    System.out.println("O carro já está na última marcha");
                }
            }else{ // Descer marcha
                if(getMarcha() > 0){
                    descerMarcha();
                }else {
                    System.out.println("O carro está em ponto morto");
                }
            }
        }else{
            System.out.println("O carro está desligado");
        }
    }

    private void subirMarcha() {
        if(getMarcha() == 0 && getVelocidade() == 0){
            setMarcha(getMarcha()+1);
            System.out.printf("O carro subiu para a %s marcha\n",getMarcha());
        }else if (getMarcha() == 1 && getVelocidade() == 20) {
            setMarcha(getMarcha()+1);
            System.out.printf("O carro subiu para a %s marcha\n",getMarcha());
        }else if (getMarcha() == 2 && getVelocidade() == 40) {
            setMarcha(getMarcha()+1);
            System.out.printf("O carro subiu para a %s marcha\n",getMarcha());
        }else if (getMarcha() == 3 && getVelocidade() == 60) {
            setMarcha(getMarcha()+1);
            System.out.printf("O carro subiu para a %s marcha\n",getMarcha());
        }else if (getMarcha() == 4 && getVelocidade() == 80) {
            setMarcha(getMarcha()+1);
            System.out.printf("O carro subiu para a %s marcha\n",getMarcha());
        }else if (getMarcha() == 5 && getVelocidade() == 100) {
            setMarcha(getMarcha()+1);
            System.out.printf("O carro subiu para a %s marcha\n",getMarcha());
        }else{
            System.out.printf("O carro está à %s KM/h, suba a velocidade para subir a marcha\n",getVelocidade());
        }
    }

    private void descerMarcha() {
        if(getMarcha() == 6 && getVelocidade() == 100){
            setMarcha(getMarcha()-1);
            System.out.printf("O carro desceu para a %s marcha\n",getMarcha());
        }else if (getMarcha() == 5 && getVelocidade() == 80) {
            setMarcha(getMarcha()-1);
            System.out.printf("O carro desceu para a %s marcha\n",getMarcha());
        }else if (getMarcha() == 4 && getVelocidade() == 60) {
            setMarcha(getMarcha()-1);
            System.out.printf("O carro desceu para a %s marcha\n",getMarcha());
        }else if (getMarcha() == 3 && getVelocidade() == 40) {
            setMarcha(getMarcha()-1);
            System.out.printf("O carro desceu para a %s marcha\n",getMarcha());
        }else if (getMarcha() == 2 && getVelocidade() == 20) {
            setMarcha(getMarcha()-1);
            System.out.printf("O carro desceu para a %s marcha\n",getMarcha());
        }else if (getMarcha() == 1 && getVelocidade() == 0) {
            setMarcha(getMarcha()-1);
            System.out.printf("O carro desceu para a %s marcha\n",getMarcha());
        }else{
            System.out.printf("O carro está à %s KM/h, diminua a velocidade para descer a marcha\n",getVelocidade());
        }
    }
}

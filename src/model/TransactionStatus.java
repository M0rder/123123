package model;

    public enum TransactionStatus {
       PENDING("В обработке"),
       COMPLETED("Завершена"),
       FAILED("Ошибка");

       private final String description;

       TransactionStatus(String description){
           this.description = description;
       }

        public String getDescription() {
            return description;
        }

        @Override
        public String toString(){
           return description;
        }
    }


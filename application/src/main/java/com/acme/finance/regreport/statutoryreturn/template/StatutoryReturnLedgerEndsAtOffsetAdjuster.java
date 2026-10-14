package com.acme.finance.regreport.statutoryreturn.template;

public record StatutoryReturnLedgerEndsAtOffsetAdjuster(double weight) implements StatutoryReturnLedgerModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnLedger item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}

package com.acme.finance.regreport.statutoryreturn.template;

public record PercentStatutoryReturnLedgerAdjuster(double percent) implements StatutoryReturnLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

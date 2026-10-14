package com.acme.finance.regreport.statutoryreturn.template;

public record MinimumStatutoryReturnLedgerAdjuster(double minimum) implements StatutoryReturnLedgerModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StatutoryReturnLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

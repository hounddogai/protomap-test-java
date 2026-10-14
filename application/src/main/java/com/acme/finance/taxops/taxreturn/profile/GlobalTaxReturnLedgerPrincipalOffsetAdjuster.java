package com.acme.finance.taxops.taxreturn.profile;

public record GlobalTaxReturnLedgerPrincipalOffsetAdjuster(double weight) implements GlobalTaxReturnLedgerStep {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(GlobalTaxReturnLedger item, double value) {
        return value + item.getPrincipal() * weight;
    }
}

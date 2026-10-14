package com.acme.finance.leasing.amortization.amortizationdraft;

public record PercentAmortizationLedgerAdjuster(double percent) implements AmortizationLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AmortizationLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

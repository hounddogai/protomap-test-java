package com.acme.finance.fpna.planversion.ledger;

public record PercentStrictPlanVersionLedgerAdjuster(double percent) implements StrictPlanVersionLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictPlanVersionLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

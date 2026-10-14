package com.acme.finance.fpna.headcountplan.ledger;

public record PercentRegionalHeadcountPlanLedgerAdjuster(
        double percent) implements RegionalHeadcountPlanLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalHeadcountPlanLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

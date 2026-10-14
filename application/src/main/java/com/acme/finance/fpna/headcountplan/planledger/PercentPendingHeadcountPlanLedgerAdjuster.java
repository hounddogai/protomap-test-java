package com.acme.finance.fpna.headcountplan.planledger;

public record PercentPendingHeadcountPlanLedgerAdjuster(double percent) implements PendingHeadcountPlanLedgerFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingHeadcountPlanLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

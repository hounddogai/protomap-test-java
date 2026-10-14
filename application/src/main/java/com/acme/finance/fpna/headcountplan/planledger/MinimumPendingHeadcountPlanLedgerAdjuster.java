package com.acme.finance.fpna.headcountplan.planledger;

public record MinimumPendingHeadcountPlanLedgerAdjuster(double minimum) implements PendingHeadcountPlanLedgerFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingHeadcountPlanLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

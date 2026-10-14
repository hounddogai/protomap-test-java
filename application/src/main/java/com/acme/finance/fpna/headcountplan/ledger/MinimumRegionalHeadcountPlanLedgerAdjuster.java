package com.acme.finance.fpna.headcountplan.ledger;

public record MinimumRegionalHeadcountPlanLedgerAdjuster(
        double minimum) implements RegionalHeadcountPlanLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalHeadcountPlanLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

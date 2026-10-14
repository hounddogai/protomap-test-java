package com.acme.finance.fpna.headcountplan.ledger;

public record CapRegionalHeadcountPlanLedgerAdjuster(double cap) implements RegionalHeadcountPlanLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalHeadcountPlanLedger item, double value) {
        return Math.min(value, cap);
    }
}

package com.acme.finance.fpna.headcountplan.defaultplanledger;

public record CapLegacyHeadcountPlanLedgerAdjuster(double cap) implements LegacyHeadcountPlanLedgerStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyHeadcountPlanLedger item, double value) {
        return Math.min(value, cap);
    }
}

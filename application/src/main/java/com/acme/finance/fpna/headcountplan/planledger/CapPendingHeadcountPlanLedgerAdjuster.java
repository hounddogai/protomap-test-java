package com.acme.finance.fpna.headcountplan.planledger;

public record CapPendingHeadcountPlanLedgerAdjuster(double cap) implements PendingHeadcountPlanLedgerFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingHeadcountPlanLedger item, double value) {
        return Math.min(value, cap);
    }
}

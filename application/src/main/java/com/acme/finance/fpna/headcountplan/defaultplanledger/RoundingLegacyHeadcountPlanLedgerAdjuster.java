package com.acme.finance.fpna.headcountplan.defaultplanledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyHeadcountPlanLedgerAdjuster(double step) implements LegacyHeadcountPlanLedgerStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyHeadcountPlanLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}

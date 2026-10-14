package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalHeadcountPlanLedgerAdjuster(double step) implements RegionalHeadcountPlanLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalHeadcountPlanLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}

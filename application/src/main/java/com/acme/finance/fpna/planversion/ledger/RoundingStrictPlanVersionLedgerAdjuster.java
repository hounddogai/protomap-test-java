package com.acme.finance.fpna.planversion.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictPlanVersionLedgerAdjuster(double step) implements StrictPlanVersionLedgerModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictPlanVersionLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}

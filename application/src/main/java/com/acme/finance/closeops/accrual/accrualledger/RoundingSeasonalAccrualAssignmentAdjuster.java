package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalAccrualAssignmentAdjuster(double step) implements SeasonalAccrualAssignmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalAccrualAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}

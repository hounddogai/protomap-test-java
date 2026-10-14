package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotAssignmentAdjuster(double step) implements TaxLotAssignmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}

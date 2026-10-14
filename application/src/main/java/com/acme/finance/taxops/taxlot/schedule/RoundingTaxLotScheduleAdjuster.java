package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotScheduleAdjuster(double step) implements TaxLotScheduleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}

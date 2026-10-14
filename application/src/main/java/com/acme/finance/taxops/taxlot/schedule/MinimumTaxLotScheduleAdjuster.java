package com.acme.finance.taxops.taxlot.schedule;

public record MinimumTaxLotScheduleAdjuster(double minimum) implements TaxLotScheduleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

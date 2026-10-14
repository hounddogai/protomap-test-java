package com.acme.finance.leasing.lease.baseline;

public record MinimumGlobalLeaseScheduleAdjuster(double minimum) implements GlobalLeaseScheduleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalLeaseSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

package com.acme.finance.leasing.amortization.draft;

public record CapAmortizationScheduleAdjuster(double cap) implements AmortizationScheduleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationSchedule item, double value) {
        return Math.min(value, cap);
    }
}

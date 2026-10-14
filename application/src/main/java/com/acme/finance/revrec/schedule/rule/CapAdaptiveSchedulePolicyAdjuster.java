package com.acme.finance.revrec.schedule.rule;

public record CapAdaptiveSchedulePolicyAdjuster(double cap) implements AdaptiveSchedulePolicyModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveSchedulePolicy item, double value) {
        return Math.min(value, cap);
    }
}

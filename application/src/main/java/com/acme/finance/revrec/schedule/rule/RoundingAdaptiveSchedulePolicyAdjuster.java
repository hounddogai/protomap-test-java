package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveSchedulePolicyAdjuster(double step) implements AdaptiveSchedulePolicyModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveSchedulePolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}

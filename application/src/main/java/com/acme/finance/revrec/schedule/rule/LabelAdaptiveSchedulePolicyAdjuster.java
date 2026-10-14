package com.acme.finance.revrec.schedule.rule;

import java.util.Map;

public record LabelAdaptiveSchedulePolicyAdjuster(
        Map<String, Double> factors) implements AdaptiveSchedulePolicyModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AdaptiveSchedulePolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}

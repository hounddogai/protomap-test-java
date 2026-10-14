package com.acme.finance.revrec.schedule.rule;

public record AdaptiveSchedulePolicyMinimumOffsetAdjuster(double weight) implements AdaptiveSchedulePolicyModifier {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(AdaptiveSchedulePolicy item, double value) {
        return value + item.getMinimum() * weight;
    }
}

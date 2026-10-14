package com.acme.finance.spendctl.spendlimit.limitrule;

public record WeightedSpendLimitRulePriorityOffsetAdjuster(double weight) implements WeightedSpendLimitRuleStep {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(WeightedSpendLimitRule item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}

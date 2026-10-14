package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingDriverRuleAdjuster(double step) implements PendingDriverRuleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingDriverRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}

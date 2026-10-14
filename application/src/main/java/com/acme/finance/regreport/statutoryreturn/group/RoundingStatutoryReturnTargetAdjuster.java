package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnTargetAdjuster(double step) implements StatutoryReturnTargetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}

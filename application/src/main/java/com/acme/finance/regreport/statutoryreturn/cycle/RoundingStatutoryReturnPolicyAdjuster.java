package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnPolicyAdjuster(double step) implements StatutoryReturnPolicyFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}

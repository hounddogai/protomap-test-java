package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultContractGroupAdjuster(double step) implements DefaultContractGroupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultContractGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}

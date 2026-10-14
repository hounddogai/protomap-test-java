package com.acme.finance.revrec.contract.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultContractRequestAdjuster(double step) implements DefaultContractRequestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultContractRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}

package com.acme.finance.revrec.contract.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientContractVarianceAdjuster(double step) implements LenientContractVarianceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientContractVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}

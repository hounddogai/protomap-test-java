package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractSegmentAdjuster(double step) implements ContractSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}

package com.acme.finance.revrec.contract.contractbundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedContractProfileAdjuster(double step) implements BatchedContractProfileModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedContractProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}

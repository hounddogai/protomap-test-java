package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractCheckpointAdjuster(double step) implements ContractCheckpointModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}

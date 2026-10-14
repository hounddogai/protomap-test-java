package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryContractCycleAdjuster(double step) implements PrimaryContractCycleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryContractCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}

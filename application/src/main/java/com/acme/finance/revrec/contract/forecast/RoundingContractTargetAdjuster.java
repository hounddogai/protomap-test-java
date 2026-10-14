package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractTargetAdjuster(double step) implements ContractTargetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}

package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractRollupAdjuster(double step) implements ContractRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}

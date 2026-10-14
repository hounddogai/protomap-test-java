package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractSummaryAdjuster(double step) implements ContractSummaryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}

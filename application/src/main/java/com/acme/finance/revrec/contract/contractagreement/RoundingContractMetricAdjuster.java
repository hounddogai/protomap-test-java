package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractMetricAdjuster(double step) implements ContractMetricModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}

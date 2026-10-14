package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractGroupAdjuster(double step) implements ContractGroupStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}

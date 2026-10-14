package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractExceptionAdjuster(double step) implements ContractExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractException item, double value) {
        return Numbers.roundTo(value, step);
    }
}

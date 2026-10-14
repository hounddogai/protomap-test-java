package com.acme.finance.revrec.contract.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingContractRuleAdjuster(double step) implements ContractRuleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ContractRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}

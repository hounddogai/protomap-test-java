package com.acme.finance.revrec.contract.rule;

public record CapContractRuleAdjuster(double cap) implements ContractRuleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ContractRule item, double value) {
        return Math.min(value, cap);
    }
}

package com.acme.finance.revrec.contract.rule;

public record ContractRuleDiscountOffsetAdjuster(double weight) implements ContractRuleStep {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(ContractRule item, double value) {
        return value + item.getDiscount() * weight;
    }
}

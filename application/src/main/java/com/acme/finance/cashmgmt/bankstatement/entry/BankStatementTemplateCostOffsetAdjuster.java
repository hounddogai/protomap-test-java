package com.acme.finance.cashmgmt.bankstatement.entry;

public record BankStatementTemplateCostOffsetAdjuster(double weight) implements BankStatementTemplateModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(BankStatementTemplate item, double value) {
        return value + item.getCost() * weight;
    }
}

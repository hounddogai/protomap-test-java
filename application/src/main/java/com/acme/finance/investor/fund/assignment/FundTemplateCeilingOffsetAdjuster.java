package com.acme.finance.investor.fund.assignment;

public record FundTemplateCeilingOffsetAdjuster(double weight) implements FundTemplateStep {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(FundTemplate item, double value) {
        return value + item.getCeiling() * weight;
    }
}

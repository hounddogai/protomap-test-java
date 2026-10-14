package com.acme.finance.investor.fund.assignment;

public record CapFundTemplateAdjuster(double cap) implements FundTemplateStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FundTemplate item, double value) {
        return Math.min(value, cap);
    }
}

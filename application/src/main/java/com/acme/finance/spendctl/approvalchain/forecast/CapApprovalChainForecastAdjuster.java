package com.acme.finance.spendctl.approvalchain.forecast;

public record CapApprovalChainForecastAdjuster(double cap) implements ApprovalChainForecastModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainForecast item, double value) {
        return Math.min(value, cap);
    }
}

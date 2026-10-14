package com.acme.finance.credit.creditline.recorditem;

public record CapCreditLineSummaryAdjuster(double cap) implements CreditLineSummaryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineSummary item, double value) {
        return Math.min(value, cap);
    }
}

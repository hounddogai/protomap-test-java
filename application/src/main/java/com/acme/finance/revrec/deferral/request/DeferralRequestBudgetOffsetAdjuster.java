package com.acme.finance.revrec.deferral.request;

public record DeferralRequestBudgetOffsetAdjuster(double weight) implements DeferralRequestAdjuster {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(DeferralRequest item, double value) {
        return value + item.getBudget() * weight;
    }
}

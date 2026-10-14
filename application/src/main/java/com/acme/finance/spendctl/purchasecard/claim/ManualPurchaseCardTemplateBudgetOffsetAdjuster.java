package com.acme.finance.spendctl.purchasecard.claim;

public record ManualPurchaseCardTemplateBudgetOffsetAdjuster(
        double weight) implements ManualPurchaseCardTemplateModifier {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(ManualPurchaseCardTemplate item, double value) {
        return value + item.getBudget() * weight;
    }
}

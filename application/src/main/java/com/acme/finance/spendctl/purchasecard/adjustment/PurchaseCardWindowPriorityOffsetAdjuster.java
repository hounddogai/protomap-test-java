package com.acme.finance.spendctl.purchasecard.adjustment;

public record PurchaseCardWindowPriorityOffsetAdjuster(double weight) implements PurchaseCardWindowAdjuster {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(PurchaseCardWindow item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}

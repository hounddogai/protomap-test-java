package com.acme.finance.closeops.reconciliation.agreement;

public record CapReconciliationTemplateAdjuster(double cap) implements ReconciliationTemplateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationTemplate item, double value) {
        return Math.min(value, cap);
    }
}

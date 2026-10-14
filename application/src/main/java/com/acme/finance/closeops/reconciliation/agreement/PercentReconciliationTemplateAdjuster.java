package com.acme.finance.closeops.reconciliation.agreement;

public record PercentReconciliationTemplateAdjuster(double percent) implements ReconciliationTemplateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

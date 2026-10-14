package com.acme.finance.regreport.template.policy;

public record MinimumPendingTemplateDraftAdjuster(double minimum) implements PendingTemplateDraftAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingTemplateDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

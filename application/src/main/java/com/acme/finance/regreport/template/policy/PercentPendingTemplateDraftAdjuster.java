package com.acme.finance.regreport.template.policy;

public record PercentPendingTemplateDraftAdjuster(double percent) implements PendingTemplateDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingTemplateDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

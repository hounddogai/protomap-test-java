package com.acme.finance.regreport.template.policy;

public record CapPendingTemplateDraftAdjuster(double cap) implements PendingTemplateDraftAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingTemplateDraft item, double value) {
        return Math.min(value, cap);
    }
}

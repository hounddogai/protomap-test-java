package com.acme.finance.regreport.template.notice;

public record CapTemplateSnapshotAdjuster(double cap) implements TemplateSnapshotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateSnapshot item, double value) {
        return Math.min(value, cap);
    }
}

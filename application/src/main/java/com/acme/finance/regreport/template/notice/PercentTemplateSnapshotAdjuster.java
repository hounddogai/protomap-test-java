package com.acme.finance.regreport.template.notice;

public record PercentTemplateSnapshotAdjuster(double percent) implements TemplateSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

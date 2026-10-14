package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateSnapshotAdjuster(double step) implements TemplateSnapshotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}

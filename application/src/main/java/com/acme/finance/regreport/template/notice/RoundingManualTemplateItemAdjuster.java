package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualTemplateItemAdjuster(double step) implements ManualTemplateItemAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualTemplateItem item, double value) {
        return Numbers.roundTo(value, step);
    }
}

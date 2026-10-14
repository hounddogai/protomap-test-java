package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateNoticeAdjuster(double step) implements TemplateNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}

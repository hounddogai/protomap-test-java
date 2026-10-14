package com.acme.finance.regreport.template.notice;

public record CapTemplateNoticeAdjuster(double cap) implements TemplateNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateNotice item, double value) {
        return Math.min(value, cap);
    }
}

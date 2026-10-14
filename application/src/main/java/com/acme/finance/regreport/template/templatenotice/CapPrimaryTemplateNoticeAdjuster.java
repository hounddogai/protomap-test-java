package com.acme.finance.regreport.template.templatenotice;

public record CapPrimaryTemplateNoticeAdjuster(double cap) implements PrimaryTemplateNoticeFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryTemplateNotice item, double value) {
        return Math.min(value, cap);
    }
}

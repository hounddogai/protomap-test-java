package com.acme.finance.regreport.template.templatenotice;

public record MinimumPrimaryTemplateNoticeAdjuster(double minimum) implements PrimaryTemplateNoticeFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryTemplateNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

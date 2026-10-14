package com.acme.finance.regreport.template.notice;

public record MinimumManualTemplateItemAdjuster(double minimum) implements ManualTemplateItemAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualTemplateItem item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

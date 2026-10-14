package com.acme.finance.regreport.template.templateaudit;

public record MinimumTemplateSlotAdjuster(double minimum) implements TemplateSlotStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TemplateSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

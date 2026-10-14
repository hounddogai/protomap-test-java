package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTemplateOverrideAdjuster(
        Registry flags,
        String flag,
        double percent) implements TemplateOverrideStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TemplateOverride item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

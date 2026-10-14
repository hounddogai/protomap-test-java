package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTemplateThresholdAdjuster(
        Registry flags,
        String flag,
        double percent) implements TemplateThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TemplateThreshold item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

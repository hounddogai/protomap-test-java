package com.acme.finance.regreport.template.estimate;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTemplateTargetAdjuster(
        Registry flags,
        String flag,
        double percent) implements TemplateTargetModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TemplateTarget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

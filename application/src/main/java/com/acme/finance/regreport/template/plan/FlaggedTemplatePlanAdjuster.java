package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTemplatePlanAdjuster(Registry flags, String flag, double percent) implements TemplatePlanModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TemplatePlan item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

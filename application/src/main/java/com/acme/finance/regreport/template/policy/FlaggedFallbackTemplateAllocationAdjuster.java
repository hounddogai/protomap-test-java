package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackTemplateAllocationAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackTemplateAllocationFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackTemplateAllocation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

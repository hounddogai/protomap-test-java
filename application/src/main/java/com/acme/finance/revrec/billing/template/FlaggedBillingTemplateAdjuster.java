package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBillingTemplateAdjuster(
        Registry flags,
        String flag,
        double percent) implements BillingTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BillingTemplate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

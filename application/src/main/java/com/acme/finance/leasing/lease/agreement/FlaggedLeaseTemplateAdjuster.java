package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLeaseTemplateAdjuster(Registry flags, String flag, double percent) implements LeaseTemplateFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LeaseTemplate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

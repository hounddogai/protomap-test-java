package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedProvisionDigestAdjuster(
        Registry flags,
        String flag,
        double percent) implements ProvisionDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ProvisionDigest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

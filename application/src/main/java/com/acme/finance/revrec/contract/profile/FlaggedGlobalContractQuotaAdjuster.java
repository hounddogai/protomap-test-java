package com.acme.finance.revrec.contract.profile;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalContractQuotaAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalContractQuotaStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalContractQuota item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

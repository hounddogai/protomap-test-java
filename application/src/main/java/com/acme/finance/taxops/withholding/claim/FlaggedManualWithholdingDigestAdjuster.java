package com.acme.finance.taxops.withholding.claim;

import com.acme.finance.kit.flags.Registry;

public record FlaggedManualWithholdingDigestAdjuster(
        Registry flags,
        String flag,
        double percent) implements ManualWithholdingDigestStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ManualWithholdingDigest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedConsolidationDigestAdjuster(
        Registry flags,
        String flag,
        double percent) implements ConsolidationDigestFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ConsolidationDigest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

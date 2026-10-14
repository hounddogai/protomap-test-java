package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedRightOfUseDraftAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedRightOfUseDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedRightOfUseDraft item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

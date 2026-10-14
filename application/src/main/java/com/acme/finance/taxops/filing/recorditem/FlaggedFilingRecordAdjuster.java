package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFilingRecordAdjuster(Registry flags, String flag, double percent) implements FilingRecordStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FilingRecord item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

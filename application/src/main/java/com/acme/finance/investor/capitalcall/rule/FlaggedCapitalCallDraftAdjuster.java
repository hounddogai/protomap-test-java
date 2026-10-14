package com.acme.finance.investor.capitalcall.rule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCapitalCallDraftAdjuster(
        Registry flags,
        String flag,
        double percent) implements CapitalCallDraftFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CapitalCallDraft item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientTaxReturnDraftAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientTaxReturnDraftAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientTaxReturnDraft item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

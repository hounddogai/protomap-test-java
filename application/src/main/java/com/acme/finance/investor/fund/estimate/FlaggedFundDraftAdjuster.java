package com.acme.finance.investor.fund.estimate;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFundDraftAdjuster(Registry flags, String flag, double percent) implements FundDraftModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FundDraft item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFundDigestAdjuster(Registry flags, String flag, double percent) implements FundDigestModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FundDigest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

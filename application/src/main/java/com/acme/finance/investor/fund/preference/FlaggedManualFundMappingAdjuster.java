package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.flags.Registry;

public record FlaggedManualFundMappingAdjuster(
        Registry flags,
        String flag,
        double percent) implements ManualFundMappingModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ManualFundMapping item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

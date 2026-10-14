package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAmortizationProfileAdjuster(
        Registry flags,
        String flag,
        double percent) implements AmortizationProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AmortizationProfile item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

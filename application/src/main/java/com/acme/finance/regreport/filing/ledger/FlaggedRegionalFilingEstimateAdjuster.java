package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRegionalFilingEstimateAdjuster(
        Registry flags,
        String flag,
        double percent) implements RegionalFilingEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RegionalFilingEstimate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

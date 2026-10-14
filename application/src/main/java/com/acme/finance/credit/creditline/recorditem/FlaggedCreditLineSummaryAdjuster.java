package com.acme.finance.credit.creditline.recorditem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCreditLineSummaryAdjuster(
        Registry flags,
        String flag,
        double percent) implements CreditLineSummaryModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CreditLineSummary item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

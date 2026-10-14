package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFundAssignmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements FundAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FundAssignment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

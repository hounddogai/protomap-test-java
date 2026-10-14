package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAmortizationAssignmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements AmortizationAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AmortizationAssignment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

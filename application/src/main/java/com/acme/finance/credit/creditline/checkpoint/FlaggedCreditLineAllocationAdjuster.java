package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCreditLineAllocationAdjuster(
        Registry flags,
        String flag,
        double percent) implements CreditLineAllocationStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CreditLineAllocation item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

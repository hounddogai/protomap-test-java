package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPendingContractScoreAdjuster(
        Registry flags,
        String flag,
        double percent) implements PendingContractScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PendingContractScore item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

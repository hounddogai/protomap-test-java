package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLimitBreachProposalAdjuster(
        Registry flags,
        String flag,
        double percent) implements LimitBreachProposalFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LimitBreachProposal item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

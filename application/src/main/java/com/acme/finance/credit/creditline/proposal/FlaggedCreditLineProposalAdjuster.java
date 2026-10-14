package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCreditLineProposalAdjuster(
        Registry flags,
        String flag,
        double percent) implements CreditLineProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CreditLineProposal item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

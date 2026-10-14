package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWithholdingProposalAdjuster(
        Registry flags,
        String flag,
        double percent) implements WithholdingProposalFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WithholdingProposal item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

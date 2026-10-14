package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalRenewalProposalAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalRenewalProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalRenewalProposal item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

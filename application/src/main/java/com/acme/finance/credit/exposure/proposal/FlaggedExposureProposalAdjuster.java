package com.acme.finance.credit.exposure.proposal;

import com.acme.finance.kit.flags.Registry;

public record FlaggedExposureProposalAdjuster(
        Registry flags,
        String flag,
        double percent) implements ExposureProposalFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ExposureProposal item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

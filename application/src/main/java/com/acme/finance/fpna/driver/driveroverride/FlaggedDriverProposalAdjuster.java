package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDriverProposalAdjuster(
        Registry flags,
        String flag,
        double percent) implements DriverProposalModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DriverProposal item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}

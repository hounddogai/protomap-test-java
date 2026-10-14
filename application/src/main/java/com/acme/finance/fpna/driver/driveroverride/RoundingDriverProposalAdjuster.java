package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDriverProposalAdjuster(double step) implements DriverProposalModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DriverProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}

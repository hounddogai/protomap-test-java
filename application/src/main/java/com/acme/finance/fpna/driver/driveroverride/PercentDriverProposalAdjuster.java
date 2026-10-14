package com.acme.finance.fpna.driver.driveroverride;

public record PercentDriverProposalAdjuster(double percent) implements DriverProposalModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DriverProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

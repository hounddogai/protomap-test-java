package com.acme.finance.fpna.driver.driveroverride;

public record DriverProposalRateOffsetAdjuster(double weight) implements DriverProposalModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(DriverProposal item, double value) {
        return value + item.getRate() * weight;
    }
}

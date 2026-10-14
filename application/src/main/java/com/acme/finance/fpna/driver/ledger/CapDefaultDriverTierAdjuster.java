package com.acme.finance.fpna.driver.ledger;

public record CapDefaultDriverTierAdjuster(double cap) implements DefaultDriverTierStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultDriverTier item, double value) {
        return Math.min(value, cap);
    }
}

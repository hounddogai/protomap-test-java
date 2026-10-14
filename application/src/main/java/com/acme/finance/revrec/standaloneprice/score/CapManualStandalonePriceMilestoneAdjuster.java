package com.acme.finance.revrec.standaloneprice.score;

public record CapManualStandalonePriceMilestoneAdjuster(double cap) implements ManualStandalonePriceMilestoneFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualStandalonePriceMilestone item, double value) {
        return Math.min(value, cap);
    }
}

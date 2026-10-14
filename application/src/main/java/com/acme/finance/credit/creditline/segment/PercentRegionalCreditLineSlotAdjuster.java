package com.acme.finance.credit.creditline.segment;

public record PercentRegionalCreditLineSlotAdjuster(double percent) implements RegionalCreditLineSlotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalCreditLineSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

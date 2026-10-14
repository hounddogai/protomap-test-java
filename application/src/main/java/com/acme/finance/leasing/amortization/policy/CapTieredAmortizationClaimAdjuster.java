package com.acme.finance.leasing.amortization.policy;

public record CapTieredAmortizationClaimAdjuster(double cap) implements TieredAmortizationClaimModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredAmortizationClaim item, double value) {
        return Math.min(value, cap);
    }
}

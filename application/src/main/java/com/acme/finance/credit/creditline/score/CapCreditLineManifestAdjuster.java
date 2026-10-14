package com.acme.finance.credit.creditline.score;

public record CapCreditLineManifestAdjuster(double cap) implements CreditLineManifestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineManifest item, double value) {
        return Math.min(value, cap);
    }
}

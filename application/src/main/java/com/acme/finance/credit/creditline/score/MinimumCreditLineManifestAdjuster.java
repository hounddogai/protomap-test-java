package com.acme.finance.credit.creditline.score;

public record MinimumCreditLineManifestAdjuster(double minimum) implements CreditLineManifestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

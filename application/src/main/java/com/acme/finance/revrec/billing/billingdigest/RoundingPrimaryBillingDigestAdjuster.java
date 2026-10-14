package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryBillingDigestAdjuster(double step) implements PrimaryBillingDigestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryBillingDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}

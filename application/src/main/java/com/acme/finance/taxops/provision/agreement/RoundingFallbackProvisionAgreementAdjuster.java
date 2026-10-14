package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackProvisionAgreementAdjuster(double step) implements FallbackProvisionAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackProvisionAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}

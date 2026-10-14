package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseAgreementAdjuster(double step) implements LeaseAgreementModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}

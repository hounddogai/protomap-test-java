package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitAgreementAdjuster(double step) implements SpendLimitAgreementStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}

package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseAgreementAdjuster(double step) implements RightOfUseAgreementModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}

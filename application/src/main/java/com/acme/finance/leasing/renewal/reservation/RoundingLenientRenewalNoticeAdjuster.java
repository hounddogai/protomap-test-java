package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientRenewalNoticeAdjuster(double step) implements LenientRenewalNoticeModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientRenewalNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}

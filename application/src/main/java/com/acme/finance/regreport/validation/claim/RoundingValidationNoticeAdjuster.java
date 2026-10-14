package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationNoticeAdjuster(double step) implements ValidationNoticeFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}

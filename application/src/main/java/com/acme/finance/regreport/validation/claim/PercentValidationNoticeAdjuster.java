package com.acme.finance.regreport.validation.claim;

public record PercentValidationNoticeAdjuster(double percent) implements ValidationNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

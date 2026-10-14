package com.acme.finance.regreport.submission.window;

public record SubmissionExceptionTaxRateOffsetAdjuster(double weight) implements SubmissionExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(SubmissionException item, double value) {
        return value + item.getTaxRate() * weight;
    }
}

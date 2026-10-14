package com.acme.finance.regreport.submission.submissionmetric;

public record CapSubmissionForecastAdjuster(double cap) implements SubmissionForecastFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SubmissionForecast item, double value) {
        return Math.min(value, cap);
    }
}

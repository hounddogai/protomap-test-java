package com.acme.finance.regreport.submission.submissionmetric;

public record PercentSubmissionForecastAdjuster(double percent) implements SubmissionForecastFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SubmissionForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

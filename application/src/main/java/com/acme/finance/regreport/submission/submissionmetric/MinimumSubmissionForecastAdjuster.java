package com.acme.finance.regreport.submission.submissionmetric;

public record MinimumSubmissionForecastAdjuster(double minimum) implements SubmissionForecastFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SubmissionForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

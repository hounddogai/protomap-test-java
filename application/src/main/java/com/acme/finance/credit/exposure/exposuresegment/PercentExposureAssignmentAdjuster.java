package com.acme.finance.credit.exposure.exposuresegment;

public record PercentExposureAssignmentAdjuster(double percent) implements ExposureAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

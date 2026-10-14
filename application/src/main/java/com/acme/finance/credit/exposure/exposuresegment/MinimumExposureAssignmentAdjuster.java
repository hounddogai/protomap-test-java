package com.acme.finance.credit.exposure.exposuresegment;

public record MinimumExposureAssignmentAdjuster(double minimum) implements ExposureAssignmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ExposureAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

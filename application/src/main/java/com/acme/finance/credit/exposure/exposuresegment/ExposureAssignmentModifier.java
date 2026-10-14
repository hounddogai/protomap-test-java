package com.acme.finance.credit.exposure.exposuresegment;

/** One step of the exposure assignment calculation. */
public interface ExposureAssignmentModifier {
    String describe();

    double adjust(ExposureAssignment item, double value);
}

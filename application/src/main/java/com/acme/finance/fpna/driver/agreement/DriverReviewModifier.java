package com.acme.finance.fpna.driver.agreement;

/** One step of the driver review calculation. */
public interface DriverReviewModifier {
    String describe();

    double adjust(DriverReview item, double value);
}

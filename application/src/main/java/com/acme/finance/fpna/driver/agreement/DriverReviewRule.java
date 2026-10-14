package com.acme.finance.fpna.driver.agreement;

import java.util.List;

/** A rule a driver review must pass. Check returns its problems, or none. */
public interface DriverReviewRule {
    List<String> check(DriverReview item);
}

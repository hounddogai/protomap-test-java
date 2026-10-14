package com.acme.finance.fpna.driver.variance;

import java.util.List;

/** A rule a capped driver variance must pass. Check returns its problems, or none. */
public interface CappedDriverVarianceRule {
    List<String> check(CappedDriverVariance item);
}

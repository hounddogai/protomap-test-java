package com.acme.finance.credit.exposure.variance;

import java.util.List;

/** A rule a exposure variance must pass. Check returns its problems, or none. */
public interface ExposureVarianceRule {
    List<String> check(ExposureVariance item);
}

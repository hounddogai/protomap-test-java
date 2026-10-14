package com.acme.finance.leasing.renewal.variance;

import java.util.List;

/** A rule a lenient renewal variance must pass. Check returns its problems, or none. */
public interface LenientRenewalVarianceRule {
    List<String> check(LenientRenewalVariance item);
}

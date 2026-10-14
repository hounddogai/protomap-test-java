package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.List;

/** A rule a lenient limit breach estimate must pass. Check returns its problems, or none. */
public interface LenientLimitBreachEstimateRule {
    List<String> check(LenientLimitBreachEstimate item);
}

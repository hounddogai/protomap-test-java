package com.acme.finance.credit.creditline.lineassignment;

import java.util.List;

/** A rule a credit line estimate must pass. Check returns its problems, or none. */
public interface CreditLineEstimateRule {
    List<String> check(CreditLineEstimate item);
}

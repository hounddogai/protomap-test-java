package com.acme.finance.credit.creditline.group;

import java.util.List;

/** A rule a credit line variance must pass. Check returns its problems, or none. */
public interface CreditLineVarianceRule {
    List<String> check(CreditLineVariance item);
}

package com.acme.finance.credit.covenant.target;

import java.util.List;

/** A rule a covenant variance must pass. Check returns its problems, or none. */
public interface CovenantVarianceRule {
    List<String> check(CovenantVariance item);
}

package com.acme.finance.credit.covenant.cycle;

import java.util.List;

/** A rule a covenant threshold must pass. Check returns its problems, or none. */
public interface CovenantThresholdRule {
    List<String> check(CovenantThreshold item);
}

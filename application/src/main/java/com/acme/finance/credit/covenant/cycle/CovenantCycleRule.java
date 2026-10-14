package com.acme.finance.credit.covenant.cycle;

import java.util.List;

/** A rule a covenant cycle must pass. Check returns its problems, or none. */
public interface CovenantCycleRule {
    List<String> check(CovenantCycle item);
}

package com.acme.finance.credit.covenant.recorditem;

import java.util.List;

/** A rule a rolling covenant cycle must pass. Check returns its problems, or none. */
public interface RollingCovenantCycleRule {
    List<String> check(RollingCovenantCycle item);
}

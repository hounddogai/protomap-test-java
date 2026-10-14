package com.acme.finance.taxops.filing.cycle;

import java.util.List;

/** A rule a global filing cycle must pass. Check returns its problems, or none. */
public interface GlobalFilingCycleRule {
    List<String> check(GlobalFilingCycle item);
}

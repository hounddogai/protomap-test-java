package com.acme.finance.taxops.filing.cycle;

import java.util.List;

/** A rule a filing cycle must pass. Check returns its problems, or none. */
public interface FilingCycleRule {
    List<String> check(FilingCycle item);
}

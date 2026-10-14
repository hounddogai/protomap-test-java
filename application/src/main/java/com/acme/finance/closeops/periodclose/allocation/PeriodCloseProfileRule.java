package com.acme.finance.closeops.periodclose.allocation;

import java.util.List;

/** A rule a period close profile must pass. Check returns its problems, or none. */
public interface PeriodCloseProfileRule {
    List<String> check(PeriodCloseProfile item);
}

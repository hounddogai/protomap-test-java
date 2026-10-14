package com.acme.finance.closeops.periodclose.allocation;

import java.util.List;

/** A rule a period close preference must pass. Check returns its problems, or none. */
public interface PeriodClosePreferenceRule {
    List<String> check(PeriodClosePreference item);
}

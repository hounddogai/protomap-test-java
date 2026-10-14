package com.acme.finance.closeops.periodclose.mapping;

import java.util.List;

/** A rule a period close mapping must pass. Check returns its problems, or none. */
public interface PeriodCloseMappingRule {
    List<String> check(PeriodCloseMapping item);
}

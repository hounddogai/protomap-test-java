package com.acme.finance.closeops.periodclose.mapping;

import java.util.List;

/** A rule a period close group must pass. Check returns its problems, or none. */
public interface PeriodCloseGroupRule {
    List<String> check(PeriodCloseGroup item);
}

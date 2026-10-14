package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.List;

/** A rule a spend limit assignment must pass. Check returns its problems, or none. */
public interface SpendLimitAssignmentRule {
    List<String> check(SpendLimitAssignment item);
}

package com.acme.finance.closeops.accrual.rule;

import java.util.List;

/** A rule a accrual assignment must pass. Check returns its problems, or none. */
public interface AccrualAssignmentRule {
    List<String> check(AccrualAssignment item);
}

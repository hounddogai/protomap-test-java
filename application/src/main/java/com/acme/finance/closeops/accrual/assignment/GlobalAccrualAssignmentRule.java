package com.acme.finance.closeops.accrual.assignment;

import java.util.List;

/** A rule a global accrual assignment must pass. Check returns its problems, or none. */
public interface GlobalAccrualAssignmentRule {
    List<String> check(GlobalAccrualAssignment item);
}

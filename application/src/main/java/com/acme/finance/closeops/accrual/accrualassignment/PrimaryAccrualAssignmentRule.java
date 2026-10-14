package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.List;

/** A rule a primary accrual assignment must pass. Check returns its problems, or none. */
public interface PrimaryAccrualAssignmentRule {
    List<String> check(PrimaryAccrualAssignment item);
}

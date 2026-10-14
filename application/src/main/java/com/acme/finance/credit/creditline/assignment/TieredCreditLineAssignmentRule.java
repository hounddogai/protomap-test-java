package com.acme.finance.credit.creditline.assignment;

import java.util.List;

/** A rule a tiered credit line assignment must pass. Check returns its problems, or none. */
public interface TieredCreditLineAssignmentRule {
    List<String> check(TieredCreditLineAssignment item);
}

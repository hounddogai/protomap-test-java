package com.acme.finance.credit.creditline.lineplan;

import java.util.List;

/** A rule a credit line assignment must pass. Check returns its problems, or none. */
public interface CreditLineAssignmentRule {
    List<String> check(CreditLineAssignment item);
}

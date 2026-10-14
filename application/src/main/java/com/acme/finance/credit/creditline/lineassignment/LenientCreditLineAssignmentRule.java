package com.acme.finance.credit.creditline.lineassignment;

import java.util.List;

/** A rule a lenient credit line assignment must pass. Check returns its problems, or none. */
public interface LenientCreditLineAssignmentRule {
    List<String> check(LenientCreditLineAssignment item);
}

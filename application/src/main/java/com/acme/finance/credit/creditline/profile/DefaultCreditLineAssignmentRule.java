package com.acme.finance.credit.creditline.profile;

import java.util.List;

/** A rule a default credit line assignment must pass. Check returns its problems, or none. */
public interface DefaultCreditLineAssignmentRule {
    List<String> check(DefaultCreditLineAssignment item);
}

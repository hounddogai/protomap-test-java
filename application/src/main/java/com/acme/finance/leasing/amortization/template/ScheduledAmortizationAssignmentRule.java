package com.acme.finance.leasing.amortization.template;

import java.util.List;

/** A rule a scheduled amortization assignment must pass. Check returns its problems, or none. */
public interface ScheduledAmortizationAssignmentRule {
    List<String> check(ScheduledAmortizationAssignment item);
}

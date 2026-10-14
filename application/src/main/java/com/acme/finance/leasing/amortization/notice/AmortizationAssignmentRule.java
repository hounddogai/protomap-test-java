package com.acme.finance.leasing.amortization.notice;

import java.util.List;

/** A rule a amortization assignment must pass. Check returns its problems, or none. */
public interface AmortizationAssignmentRule {
    List<String> check(AmortizationAssignment item);
}

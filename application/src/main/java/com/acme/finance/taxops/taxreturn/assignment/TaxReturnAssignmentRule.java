package com.acme.finance.taxops.taxreturn.assignment;

import java.util.List;

/** A rule a tax return assignment must pass. Check returns its problems, or none. */
public interface TaxReturnAssignmentRule {
    List<String> check(TaxReturnAssignment item);
}

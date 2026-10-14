package com.acme.finance.investor.fund.assignment;

import java.util.List;

/** A rule a fund assignment must pass. Check returns its problems, or none. */
public interface FundAssignmentRule {
    List<String> check(FundAssignment item);
}

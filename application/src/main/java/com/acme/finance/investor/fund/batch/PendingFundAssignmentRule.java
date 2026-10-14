package com.acme.finance.investor.fund.batch;

import java.util.List;

/** A rule a pending fund assignment must pass. Check returns its problems, or none. */
public interface PendingFundAssignmentRule {
    List<String> check(PendingFundAssignment item);
}

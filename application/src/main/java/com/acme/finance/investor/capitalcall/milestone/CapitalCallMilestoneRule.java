package com.acme.finance.investor.capitalcall.milestone;

import java.util.List;

/** A rule a capital call milestone must pass. Check returns its problems, or none. */
public interface CapitalCallMilestoneRule {
    List<String> check(CapitalCallMilestone item);
}

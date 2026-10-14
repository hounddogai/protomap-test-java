package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.List;

/** A rule a fallback capital call assignment must pass. Check returns its problems, or none. */
public interface FallbackCapitalCallAssignmentRule {
    List<String> check(FallbackCapitalCallAssignment item);
}

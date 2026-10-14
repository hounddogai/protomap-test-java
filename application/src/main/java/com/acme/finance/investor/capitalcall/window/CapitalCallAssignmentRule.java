package com.acme.finance.investor.capitalcall.window;

import java.util.List;

/** A rule a capital call assignment must pass. Check returns its problems, or none. */
public interface CapitalCallAssignmentRule {
    List<String> check(CapitalCallAssignment item);
}

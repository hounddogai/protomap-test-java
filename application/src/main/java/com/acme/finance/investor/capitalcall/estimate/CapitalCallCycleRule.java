package com.acme.finance.investor.capitalcall.estimate;

import java.util.List;

/** A rule a capital call cycle must pass. Check returns its problems, or none. */
public interface CapitalCallCycleRule {
    List<String> check(CapitalCallCycle item);
}

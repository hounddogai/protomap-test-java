package com.acme.finance.investor.capitalcall.callcycle;

import java.util.List;

/** A rule a lenient capital call threshold must pass. Check returns its problems, or none. */
public interface LenientCapitalCallThresholdRule {
    List<String> check(LenientCapitalCallThreshold item);
}

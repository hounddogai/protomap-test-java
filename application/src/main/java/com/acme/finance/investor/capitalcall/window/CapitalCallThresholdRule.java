package com.acme.finance.investor.capitalcall.window;

import java.util.List;

/** A rule a capital call threshold must pass. Check returns its problems, or none. */
public interface CapitalCallThresholdRule {
    List<String> check(CapitalCallThreshold item);
}

package com.acme.finance.investor.capitalcall.policy;

import java.util.List;

/** A rule a capital call bundle must pass. Check returns its problems, or none. */
public interface CapitalCallBundleRule {
    List<String> check(CapitalCallBundle item);
}

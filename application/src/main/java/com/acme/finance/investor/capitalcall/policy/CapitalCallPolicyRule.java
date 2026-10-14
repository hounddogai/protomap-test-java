package com.acme.finance.investor.capitalcall.policy;

import java.util.List;

/** A rule a capital call policy must pass. Check returns its problems, or none. */
public interface CapitalCallPolicyRule {
    List<String> check(CapitalCallPolicy item);
}

package com.acme.finance.investor.capitalcall.policy;

import java.util.List;

/** A rule a capital call request must pass. Check returns its problems, or none. */
public interface CapitalCallRequestRule {
    List<String> check(CapitalCallRequest item);
}

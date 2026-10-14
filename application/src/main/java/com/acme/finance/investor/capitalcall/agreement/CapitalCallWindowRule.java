package com.acme.finance.investor.capitalcall.agreement;

import java.util.List;

/** A rule a capital call window must pass. Check returns its problems, or none. */
public interface CapitalCallWindowRule {
    List<String> check(CapitalCallWindow item);
}

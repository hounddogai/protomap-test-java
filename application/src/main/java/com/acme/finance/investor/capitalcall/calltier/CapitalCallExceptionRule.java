package com.acme.finance.investor.capitalcall.calltier;

import java.util.List;

/** A rule a capital call exception must pass. Check returns its problems, or none. */
public interface CapitalCallExceptionRule {
    List<String> check(CapitalCallException item);
}

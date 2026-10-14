package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.List;

/** A rule a strict policy breach window must pass. Check returns its problems, or none. */
public interface StrictPolicyBreachWindowRule {
    List<String> check(StrictPolicyBreachWindow item);
}

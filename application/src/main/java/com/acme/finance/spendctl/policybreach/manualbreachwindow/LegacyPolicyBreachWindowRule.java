package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.List;

/** A rule a legacy policy breach window must pass. Check returns its problems, or none. */
public interface LegacyPolicyBreachWindowRule {
    List<String> check(LegacyPolicyBreachWindow item);
}

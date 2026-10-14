package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.List;

/** A rule a adaptive policy breach window must pass. Check returns its problems, or none. */
public interface AdaptivePolicyBreachWindowRule {
    List<String> check(AdaptivePolicyBreachWindow item);
}

package com.acme.finance.taxops.taxreturn.window;

import java.util.List;

/** A rule a global tax return policy must pass. Check returns its problems, or none. */
public interface GlobalTaxReturnPolicyRule {
    List<String> check(GlobalTaxReturnPolicy item);
}

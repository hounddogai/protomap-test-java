package com.acme.finance.taxops.taxreturn.policy;

import java.util.List;

/** A rule a strict tax return policy must pass. Check returns its problems, or none. */
public interface StrictTaxReturnPolicyRule {
    List<String> check(StrictTaxReturnPolicy item);
}

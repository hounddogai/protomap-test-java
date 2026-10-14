package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.List;

/** A rule a tiered tax return policy must pass. Check returns its problems, or none. */
public interface TieredTaxReturnPolicyRule {
    List<String> check(TieredTaxReturnPolicy item);
}

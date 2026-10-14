package com.acme.finance.taxops.taxreturn.score;

import java.util.List;

/** A rule a tax return policy must pass. Check returns its problems, or none. */
public interface TaxReturnPolicyRule {
    List<String> check(TaxReturnPolicy item);
}

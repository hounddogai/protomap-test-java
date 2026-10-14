package com.acme.finance.taxops.taxreturn.draft;

import java.util.List;

/** A rule a tax return rule must pass. Check returns its problems, or none. */
public interface TaxReturnRuleRule {
    List<String> check(TaxReturnRule item);
}

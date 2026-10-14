package com.acme.finance.taxops.taxreturn.audit;

import java.util.List;

/** A rule a default tax return baseline must pass. Check returns its problems, or none. */
public interface DefaultTaxReturnBaselineRule {
    List<String> check(DefaultTaxReturnBaseline item);
}

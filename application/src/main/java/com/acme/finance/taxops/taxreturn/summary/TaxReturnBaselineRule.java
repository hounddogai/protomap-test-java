package com.acme.finance.taxops.taxreturn.summary;

import java.util.List;

/** A rule a tax return baseline must pass. Check returns its problems, or none. */
public interface TaxReturnBaselineRule {
    List<String> check(TaxReturnBaseline item);
}

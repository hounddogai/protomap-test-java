package com.acme.finance.taxops.taxreturn.review;

import java.util.List;

/** A rule a tax return mapping must pass. Check returns its problems, or none. */
public interface TaxReturnMappingRule {
    List<String> check(TaxReturnMapping item);
}

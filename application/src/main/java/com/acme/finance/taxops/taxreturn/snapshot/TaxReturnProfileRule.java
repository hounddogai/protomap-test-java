package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.List;

/** A rule a tax return profile must pass. Check returns its problems, or none. */
public interface TaxReturnProfileRule {
    List<String> check(TaxReturnProfile item);
}

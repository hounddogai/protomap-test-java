package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.List;

/** A rule a tax return variance must pass. Check returns its problems, or none. */
public interface TaxReturnVarianceRule {
    List<String> check(TaxReturnVariance item);
}

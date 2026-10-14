package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.List;

/** A rule a legacy tax return variance must pass. Check returns its problems, or none. */
public interface LegacyTaxReturnVarianceRule {
    List<String> check(LegacyTaxReturnVariance item);
}

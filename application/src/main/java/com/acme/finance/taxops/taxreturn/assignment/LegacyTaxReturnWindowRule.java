package com.acme.finance.taxops.taxreturn.assignment;

import java.util.List;

/** A rule a legacy tax return window must pass. Check returns its problems, or none. */
public interface LegacyTaxReturnWindowRule {
    List<String> check(LegacyTaxReturnWindow item);
}

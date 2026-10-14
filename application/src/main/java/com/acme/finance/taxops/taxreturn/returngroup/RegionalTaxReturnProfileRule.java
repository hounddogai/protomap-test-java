package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.List;

/** A rule a regional tax return profile must pass. Check returns its problems, or none. */
public interface RegionalTaxReturnProfileRule {
    List<String> check(RegionalTaxReturnProfile item);
}

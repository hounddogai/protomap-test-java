package com.acme.finance.taxops.taxreturn.profile;

import java.util.List;

/** A rule a primary tax return profile must pass. Check returns its problems, or none. */
public interface PrimaryTaxReturnProfileRule {
    List<String> check(PrimaryTaxReturnProfile item);
}

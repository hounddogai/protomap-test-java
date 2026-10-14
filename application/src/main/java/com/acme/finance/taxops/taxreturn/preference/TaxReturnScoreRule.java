package com.acme.finance.taxops.taxreturn.preference;

import java.util.List;

/** A rule a tax return score must pass. Check returns its problems, or none. */
public interface TaxReturnScoreRule {
    List<String> check(TaxReturnScore item);
}

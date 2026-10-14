package com.acme.finance.closeops.accrual.preference;

import java.util.List;

/** A rule a adaptive accrual entry must pass. Check returns its problems, or none. */
public interface AdaptiveAccrualEntryRule {
    List<String> check(AdaptiveAccrualEntry item);
}

package com.acme.finance.closeops.accrual.manifest;

import java.util.List;

/** A rule a accrual entry must pass. Check returns its problems, or none. */
public interface AccrualEntryRule {
    List<String> check(AccrualEntry item);
}

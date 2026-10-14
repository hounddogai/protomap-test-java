package com.acme.finance.closeops.accrual.adjustment;

import java.util.List;

/** A rule a accrual summary must pass. Check returns its problems, or none. */
public interface AccrualSummaryRule {
    List<String> check(AccrualSummary item);
}

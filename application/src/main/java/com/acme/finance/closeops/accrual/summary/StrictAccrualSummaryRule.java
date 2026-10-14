package com.acme.finance.closeops.accrual.summary;

import java.util.List;

/** A rule a strict accrual summary must pass. Check returns its problems, or none. */
public interface StrictAccrualSummaryRule {
    List<String> check(StrictAccrualSummary item);
}

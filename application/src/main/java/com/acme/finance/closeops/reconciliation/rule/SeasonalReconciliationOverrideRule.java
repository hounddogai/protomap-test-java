package com.acme.finance.closeops.reconciliation.rule;

import java.util.List;

/** A rule a seasonal reconciliation override must pass. Check returns its problems, or none. */
public interface SeasonalReconciliationOverrideRule {
    List<String> check(SeasonalReconciliationOverride item);
}

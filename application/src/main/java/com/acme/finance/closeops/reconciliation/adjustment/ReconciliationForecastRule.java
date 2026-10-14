package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.List;

/** A rule a reconciliation forecast must pass. Check returns its problems, or none. */
public interface ReconciliationForecastRule {
    List<String> check(ReconciliationForecast item);
}

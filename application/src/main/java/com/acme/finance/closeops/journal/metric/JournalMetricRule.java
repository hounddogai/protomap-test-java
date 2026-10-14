package com.acme.finance.closeops.journal.metric;

import java.util.List;

/** A rule a journal metric must pass. Check returns its problems, or none. */
public interface JournalMetricRule {
    List<String> check(JournalMetric item);
}

package com.acme.finance.leasing.renewal.summary;

import java.util.List;

/** A rule a renewal summary must pass. Check returns its problems, or none. */
public interface RenewalSummaryRule {
    List<String> check(RenewalSummary item);
}

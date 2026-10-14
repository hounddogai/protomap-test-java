package com.acme.finance.credit.exposure.proposal;

import java.util.List;

/** A rule a exposure summary must pass. Check returns its problems, or none. */
public interface ExposureSummaryRule {
    List<String> check(ExposureSummary item);
}

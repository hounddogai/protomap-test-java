package com.acme.finance.taxops.withholding.schedule;

import java.util.List;

/** A rule a pending withholding baseline must pass. Check returns its problems, or none. */
public interface PendingWithholdingBaselineRule {
    List<String> check(PendingWithholdingBaseline item);
}

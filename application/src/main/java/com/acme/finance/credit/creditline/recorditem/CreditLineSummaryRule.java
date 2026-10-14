package com.acme.finance.credit.creditline.recorditem;

import java.util.List;

/** A rule a credit line summary must pass. Check returns its problems, or none. */
public interface CreditLineSummaryRule {
    List<String> check(CreditLineSummary item);
}

package com.acme.finance.regreport.filing.filingsummary;

import java.util.List;

/** A rule a pending filing rule must pass. Check returns its problems, or none. */
public interface PendingFilingRuleRule {
    List<String> check(PendingFilingRule item);
}

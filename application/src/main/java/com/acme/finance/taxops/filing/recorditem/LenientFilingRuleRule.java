package com.acme.finance.taxops.filing.recorditem;

import java.util.List;

/** A rule a lenient filing rule must pass. Check returns its problems, or none. */
public interface LenientFilingRuleRule {
    List<String> check(LenientFilingRule item);
}

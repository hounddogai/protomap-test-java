package com.acme.finance.taxops.withholding.milestone;

import java.util.List;

/** A rule a regional withholding rule must pass. Check returns its problems, or none. */
public interface RegionalWithholdingRuleRule {
    List<String> check(RegionalWithholdingRule item);
}

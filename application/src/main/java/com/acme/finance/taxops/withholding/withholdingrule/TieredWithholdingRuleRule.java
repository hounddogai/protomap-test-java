package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.List;

/** A rule a tiered withholding rule must pass. Check returns its problems, or none. */
public interface TieredWithholdingRuleRule {
    List<String> check(TieredWithholdingRule item);
}

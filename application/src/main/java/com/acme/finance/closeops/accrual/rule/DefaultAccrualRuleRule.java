package com.acme.finance.closeops.accrual.rule;

import java.util.List;

/** A rule a default accrual rule must pass. Check returns its problems, or none. */
public interface DefaultAccrualRuleRule {
    List<String> check(DefaultAccrualRule item);
}

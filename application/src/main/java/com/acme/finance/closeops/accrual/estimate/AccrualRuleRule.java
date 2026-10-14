package com.acme.finance.closeops.accrual.estimate;

import java.util.List;

/** A rule a accrual rule must pass. Check returns its problems, or none. */
public interface AccrualRuleRule {
    List<String> check(AccrualRule item);
}

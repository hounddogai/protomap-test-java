package com.acme.finance.closeops.accrual.ledger;

import java.util.List;

/** A rule a capped accrual rule must pass. Check returns its problems, or none. */
public interface CappedAccrualRuleRule {
    List<String> check(CappedAccrualRule item);
}

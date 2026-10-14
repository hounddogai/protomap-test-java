package com.acme.finance.closeops.accrual.accrualledger;

import java.util.List;

/** A rule a seasonal accrual assignment must pass. Check returns its problems, or none. */
public interface SeasonalAccrualAssignmentRule {
    List<String> check(SeasonalAccrualAssignment item);
}

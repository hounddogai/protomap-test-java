package com.acme.finance.closeops.accrual.quota;

import java.util.List;

/** A rule a strict accrual target must pass. Check returns its problems, or none. */
public interface StrictAccrualTargetRule {
    List<String> check(StrictAccrualTarget item);
}

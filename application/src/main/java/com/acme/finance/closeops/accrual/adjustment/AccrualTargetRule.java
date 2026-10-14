package com.acme.finance.closeops.accrual.adjustment;

import java.util.List;

/** A rule a accrual target must pass. Check returns its problems, or none. */
public interface AccrualTargetRule {
    List<String> check(AccrualTarget item);
}

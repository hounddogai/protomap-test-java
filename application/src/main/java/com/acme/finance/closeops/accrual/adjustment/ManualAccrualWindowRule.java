package com.acme.finance.closeops.accrual.adjustment;

import java.util.List;

/** A rule a manual accrual window must pass. Check returns its problems, or none. */
public interface ManualAccrualWindowRule {
    List<String> check(ManualAccrualWindow item);
}

package com.acme.finance.closeops.accrual.window;

import java.util.List;

/** A rule a rolling accrual window must pass. Check returns its problems, or none. */
public interface RollingAccrualWindowRule {
    List<String> check(RollingAccrualWindow item);
}

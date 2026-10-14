package com.acme.finance.cashmgmt.cashposition.target;

import java.util.List;

/** A rule a lenient cash position target must pass. Check returns its problems, or none. */
public interface LenientCashPositionTargetRule {
    List<String> check(LenientCashPositionTarget item);
}

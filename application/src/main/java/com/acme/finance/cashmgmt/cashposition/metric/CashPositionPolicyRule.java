package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.List;

/** A rule a cash position policy must pass. Check returns its problems, or none. */
public interface CashPositionPolicyRule {
    List<String> check(CashPositionPolicy item);
}

package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.List;

/** A rule a default cash position assignment must pass. Check returns its problems, or none. */
public interface DefaultCashPositionAssignmentRule {
    List<String> check(DefaultCashPositionAssignment item);
}

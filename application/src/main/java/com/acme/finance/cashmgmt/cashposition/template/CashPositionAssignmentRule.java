package com.acme.finance.cashmgmt.cashposition.template;

import java.util.List;

/** A rule a cash position assignment must pass. Check returns its problems, or none. */
public interface CashPositionAssignmentRule {
    List<String> check(CashPositionAssignment item);
}

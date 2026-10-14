package com.acme.finance.cashmgmt.cashposition.positiondraft;

import java.util.List;

/** A rule a cash position mapping must pass. Check returns its problems, or none. */
public interface CashPositionMappingRule {
    List<String> check(CashPositionMapping item);
}

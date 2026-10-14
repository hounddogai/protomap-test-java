package com.acme.finance.cashmgmt.cashposition.template;

import java.util.List;

/** A rule a cash position template must pass. Check returns its problems, or none. */
public interface CashPositionTemplateRule {
    List<String> check(CashPositionTemplate item);
}

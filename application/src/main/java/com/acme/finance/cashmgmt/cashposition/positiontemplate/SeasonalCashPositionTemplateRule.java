package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.List;

/** A rule a seasonal cash position template must pass. Check returns its problems, or none. */
public interface SeasonalCashPositionTemplateRule {
    List<String> check(SeasonalCashPositionTemplate item);
}

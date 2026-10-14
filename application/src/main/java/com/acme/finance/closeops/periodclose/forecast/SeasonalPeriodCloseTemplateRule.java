package com.acme.finance.closeops.periodclose.forecast;

import java.util.List;

/** A rule a seasonal period close template must pass. Check returns its problems, or none. */
public interface SeasonalPeriodCloseTemplateRule {
    List<String> check(SeasonalPeriodCloseTemplate item);
}

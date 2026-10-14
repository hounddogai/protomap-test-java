package com.acme.finance.closeops.periodclose.rollup;

import java.util.List;

/** A rule a period close template must pass. Check returns its problems, or none. */
public interface PeriodCloseTemplateRule {
    List<String> check(PeriodCloseTemplate item);
}

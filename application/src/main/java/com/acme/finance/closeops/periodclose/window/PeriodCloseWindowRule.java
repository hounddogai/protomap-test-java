package com.acme.finance.closeops.periodclose.window;

import java.util.List;

/** A rule a period close window must pass. Check returns its problems, or none. */
public interface PeriodCloseWindowRule {
    List<String> check(PeriodCloseWindow item);
}

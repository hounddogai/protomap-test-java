package com.acme.finance.closeops.periodclose.window;

import java.util.List;

/** A rule a period close exception must pass. Check returns its problems, or none. */
public interface PeriodCloseExceptionRule {
    List<String> check(PeriodCloseException item);
}

package com.acme.finance.closeops.periodclose.window;

import java.util.List;

/** A rule a period close draft must pass. Check returns its problems, or none. */
public interface PeriodCloseDraftRule {
    List<String> check(PeriodCloseDraft item);
}

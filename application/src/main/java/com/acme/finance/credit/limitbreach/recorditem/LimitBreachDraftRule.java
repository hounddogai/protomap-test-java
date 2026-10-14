package com.acme.finance.credit.limitbreach.recorditem;

import java.util.List;

/** A rule a limit breach draft must pass. Check returns its problems, or none. */
public interface LimitBreachDraftRule {
    List<String> check(LimitBreachDraft item);
}

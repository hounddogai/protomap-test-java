package com.acme.finance.credit.limitbreach.metric;

import java.util.List;

/** A rule a limit breach audit must pass. Check returns its problems, or none. */
public interface LimitBreachAuditRule {
    List<String> check(LimitBreachAudit item);
}

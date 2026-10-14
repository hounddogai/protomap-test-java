package com.acme.finance.credit.limitbreach.review;

import java.util.List;

/** A rule a global limit breach audit must pass. Check returns its problems, or none. */
public interface GlobalLimitBreachAuditRule {
    List<String> check(GlobalLimitBreachAudit item);
}

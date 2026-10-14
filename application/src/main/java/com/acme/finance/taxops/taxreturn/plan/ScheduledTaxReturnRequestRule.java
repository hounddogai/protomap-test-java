package com.acme.finance.taxops.taxreturn.plan;

import java.util.List;

/** A rule a scheduled tax return request must pass. Check returns its problems, or none. */
public interface ScheduledTaxReturnRequestRule {
    List<String> check(ScheduledTaxReturnRequest item);
}

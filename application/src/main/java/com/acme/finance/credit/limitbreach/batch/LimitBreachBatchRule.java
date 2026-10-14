package com.acme.finance.credit.limitbreach.batch;

import java.util.List;

/** A rule a limit breach batch must pass. Check returns its problems, or none. */
public interface LimitBreachBatchRule {
    List<String> check(LimitBreachBatch item);
}

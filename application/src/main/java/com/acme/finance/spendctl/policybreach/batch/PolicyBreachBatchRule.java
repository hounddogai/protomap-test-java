package com.acme.finance.spendctl.policybreach.batch;

import java.util.List;

/** A rule a policy breach batch must pass. Check returns its problems, or none. */
public interface PolicyBreachBatchRule {
    List<String> check(PolicyBreachBatch item);
}

package com.acme.finance.leasing.renewal.exception;

import java.util.List;

/** A rule a batched renewal rule must pass. Check returns its problems, or none. */
public interface BatchedRenewalRuleRule {
    List<String> check(BatchedRenewalRule item);
}

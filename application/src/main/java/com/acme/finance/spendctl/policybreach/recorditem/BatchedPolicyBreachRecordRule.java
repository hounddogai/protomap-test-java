package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.List;

/** A rule a batched policy breach record must pass. Check returns its problems, or none. */
public interface BatchedPolicyBreachRecordRule {
    List<String> check(BatchedPolicyBreachRecord item);
}

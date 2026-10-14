package com.acme.finance.spendctl.policybreach.rollup;

import java.util.List;

/** A rule a manual policy breach record must pass. Check returns its problems, or none. */
public interface ManualPolicyBreachRecordRule {
    List<String> check(ManualPolicyBreachRecord item);
}

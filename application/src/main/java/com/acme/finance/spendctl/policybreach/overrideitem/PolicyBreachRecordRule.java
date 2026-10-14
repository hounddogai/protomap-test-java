package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.List;

/** A rule a policy breach record must pass. Check returns its problems, or none. */
public interface PolicyBreachRecordRule {
    List<String> check(PolicyBreachRecord item);
}

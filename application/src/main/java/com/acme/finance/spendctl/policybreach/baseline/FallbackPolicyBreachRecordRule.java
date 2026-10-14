package com.acme.finance.spendctl.policybreach.baseline;

import java.util.List;

/** A rule a fallback policy breach record must pass. Check returns its problems, or none. */
public interface FallbackPolicyBreachRecordRule {
    List<String> check(FallbackPolicyBreachRecord item);
}

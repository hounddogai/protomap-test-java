package com.acme.finance.closeops.accrual.policy;

import java.util.List;

/** A rule a accrual policy must pass. Check returns its problems, or none. */
public interface AccrualPolicyRule {
    List<String> check(AccrualPolicy item);
}

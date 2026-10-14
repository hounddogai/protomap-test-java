package com.acme.finance.closeops.accrual.policy;

import java.util.List;

/** A rule a accrual mapping must pass. Check returns its problems, or none. */
public interface AccrualMappingRule {
    List<String> check(AccrualMapping item);
}

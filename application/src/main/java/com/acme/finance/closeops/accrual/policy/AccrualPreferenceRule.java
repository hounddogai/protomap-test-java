package com.acme.finance.closeops.accrual.policy;

import java.util.List;

/** A rule a accrual preference must pass. Check returns its problems, or none. */
public interface AccrualPreferenceRule {
    List<String> check(AccrualPreference item);
}

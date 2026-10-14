package com.acme.finance.closeops.accrual.preference;

import java.util.List;

/** A rule a legacy accrual preference must pass. Check returns its problems, or none. */
public interface LegacyAccrualPreferenceRule {
    List<String> check(LegacyAccrualPreference item);
}

package com.acme.finance.closeops.accrual.preference;

import java.util.List;

/** A rule a regional accrual mapping must pass. Check returns its problems, or none. */
public interface RegionalAccrualMappingRule {
    List<String> check(RegionalAccrualMapping item);
}

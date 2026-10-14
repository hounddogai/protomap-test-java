package com.acme.finance.closeops.accrual.milestone;

import java.util.List;

/** A rule a tiered accrual manifest must pass. Check returns its problems, or none. */
public interface TieredAccrualManifestRule {
    List<String> check(TieredAccrualManifest item);
}

package com.acme.finance.closeops.accrual.slot;

import java.util.List;

/** A rule a pending accrual manifest must pass. Check returns its problems, or none. */
public interface PendingAccrualManifestRule {
    List<String> check(PendingAccrualManifest item);
}

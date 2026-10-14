package com.acme.finance.closeops.accrual.manifest;

import java.util.List;

/** A rule a accrual manifest must pass. Check returns its problems, or none. */
public interface AccrualManifestRule {
    List<String> check(AccrualManifest item);
}

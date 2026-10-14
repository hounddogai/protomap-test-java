package com.acme.finance.leasing.lease.budget;

import java.util.List;

/** A rule a global lease manifest must pass. Check returns its problems, or none. */
public interface GlobalLeaseManifestRule {
    List<String> check(GlobalLeaseManifest item);
}

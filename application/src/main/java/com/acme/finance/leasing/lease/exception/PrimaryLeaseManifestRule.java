package com.acme.finance.leasing.lease.exception;

import java.util.List;

/** A rule a primary lease manifest must pass. Check returns its problems, or none. */
public interface PrimaryLeaseManifestRule {
    List<String> check(PrimaryLeaseManifest item);
}

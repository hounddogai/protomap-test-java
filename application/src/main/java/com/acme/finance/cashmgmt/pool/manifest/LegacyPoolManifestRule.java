package com.acme.finance.cashmgmt.pool.manifest;

import java.util.List;

/** A rule a legacy pool manifest must pass. Check returns its problems, or none. */
public interface LegacyPoolManifestRule {
    List<String> check(LegacyPoolManifest item);
}

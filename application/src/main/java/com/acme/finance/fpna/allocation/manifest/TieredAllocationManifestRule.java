package com.acme.finance.fpna.allocation.manifest;

import java.util.List;

/** A rule a tiered allocation manifest must pass. Check returns its problems, or none. */
public interface TieredAllocationManifestRule {
    List<String> check(TieredAllocationManifest item);
}

package com.acme.finance.fpna.allocation.manifest;

import java.util.List;

/** A rule a allocation manifest must pass. Check returns its problems, or none. */
public interface AllocationManifestRule {
    List<String> check(AllocationManifest item);
}

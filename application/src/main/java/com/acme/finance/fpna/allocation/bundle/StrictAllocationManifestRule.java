package com.acme.finance.fpna.allocation.bundle;

import java.util.List;

/** A rule a strict allocation manifest must pass. Check returns its problems, or none. */
public interface StrictAllocationManifestRule {
    List<String> check(StrictAllocationManifest item);
}

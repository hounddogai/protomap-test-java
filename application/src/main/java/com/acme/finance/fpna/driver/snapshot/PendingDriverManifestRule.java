package com.acme.finance.fpna.driver.snapshot;

import java.util.List;

/** A rule a pending driver manifest must pass. Check returns its problems, or none. */
public interface PendingDriverManifestRule {
    List<String> check(PendingDriverManifest item);
}

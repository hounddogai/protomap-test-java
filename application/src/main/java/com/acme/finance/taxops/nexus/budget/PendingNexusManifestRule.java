package com.acme.finance.taxops.nexus.budget;

import java.util.List;

/** A rule a pending nexus manifest must pass. Check returns its problems, or none. */
public interface PendingNexusManifestRule {
    List<String> check(PendingNexusManifest item);
}

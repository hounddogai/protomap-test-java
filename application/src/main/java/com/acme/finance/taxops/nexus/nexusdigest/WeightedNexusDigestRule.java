package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.List;

/** A rule a weighted nexus digest must pass. Check returns its problems, or none. */
public interface WeightedNexusDigestRule {
    List<String> check(WeightedNexusDigest item);
}

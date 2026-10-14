package com.acme.finance.taxops.nexus.budget;

import java.util.List;

/** A rule a global nexus digest must pass. Check returns its problems, or none. */
public interface GlobalNexusDigestRule {
    List<String> check(GlobalNexusDigest item);
}

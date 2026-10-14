package com.acme.finance.fpna.allocation.bundle;

import java.util.List;

/** A rule a legacy allocation digest must pass. Check returns its problems, or none. */
public interface LegacyAllocationDigestRule {
    List<String> check(LegacyAllocationDigest item);
}

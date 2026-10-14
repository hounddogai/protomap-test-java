package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.List;

/** A rule a allocation digest must pass. Check returns its problems, or none. */
public interface AllocationDigestRule {
    List<String> check(AllocationDigest item);
}

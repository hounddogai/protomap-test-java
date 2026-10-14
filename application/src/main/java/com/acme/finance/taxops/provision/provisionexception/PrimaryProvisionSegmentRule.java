package com.acme.finance.taxops.provision.provisionexception;

import java.util.List;

/** A rule a primary provision segment must pass. Check returns its problems, or none. */
public interface PrimaryProvisionSegmentRule {
    List<String> check(PrimaryProvisionSegment item);
}

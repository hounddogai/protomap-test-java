package com.acme.finance.taxops.provision.provisionexception;

import java.util.List;

/** A rule a provision segment must pass. Check returns its problems, or none. */
public interface ProvisionSegmentRule {
    List<String> check(ProvisionSegment item);
}

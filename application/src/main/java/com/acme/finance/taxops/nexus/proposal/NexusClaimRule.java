package com.acme.finance.taxops.nexus.proposal;

import java.util.List;

/** A rule a nexus claim must pass. Check returns its problems, or none. */
public interface NexusClaimRule {
    List<String> check(NexusClaim item);
}

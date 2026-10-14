package com.acme.finance.taxops.provision.profile;

import java.util.List;

/** A rule a pending provision cycle must pass. Check returns its problems, or none. */
public interface PendingProvisionCycleRule {
    List<String> check(PendingProvisionCycle item);
}

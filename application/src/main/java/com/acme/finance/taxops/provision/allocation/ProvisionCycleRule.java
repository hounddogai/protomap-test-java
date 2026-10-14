package com.acme.finance.taxops.provision.allocation;

import java.util.List;

/** A rule a provision cycle must pass. Check returns its problems, or none. */
public interface ProvisionCycleRule {
    List<String> check(ProvisionCycle item);
}

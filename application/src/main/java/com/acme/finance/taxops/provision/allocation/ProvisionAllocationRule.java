package com.acme.finance.taxops.provision.allocation;

import java.util.List;

/** A rule a provision allocation must pass. Check returns its problems, or none. */
public interface ProvisionAllocationRule {
    List<String> check(ProvisionAllocation item);
}

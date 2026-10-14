package com.acme.finance.taxops.provision.group;

import java.util.List;

/** A rule a provision entry must pass. Check returns its problems, or none. */
public interface ProvisionEntryRule {
    List<String> check(ProvisionEntry item);
}

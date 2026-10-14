package com.acme.finance.taxops.provision.preference;

import java.util.List;

/** A rule a capped provision window must pass. Check returns its problems, or none. */
public interface CappedProvisionWindowRule {
    List<String> check(CappedProvisionWindow item);
}

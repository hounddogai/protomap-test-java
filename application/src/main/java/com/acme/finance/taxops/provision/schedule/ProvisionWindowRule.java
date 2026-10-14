package com.acme.finance.taxops.provision.schedule;

import java.util.List;

/** A rule a provision window must pass. Check returns its problems, or none. */
public interface ProvisionWindowRule {
    List<String> check(ProvisionWindow item);
}

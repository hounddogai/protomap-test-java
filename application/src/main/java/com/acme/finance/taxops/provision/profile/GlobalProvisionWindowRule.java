package com.acme.finance.taxops.provision.profile;

import java.util.List;

/** A rule a global provision window must pass. Check returns its problems, or none. */
public interface GlobalProvisionWindowRule {
    List<String> check(GlobalProvisionWindow item);
}

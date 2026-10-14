package com.acme.finance.taxops.provision.provisionprofile;

import java.util.List;

/** A rule a pending provision profile must pass. Check returns its problems, or none. */
public interface PendingProvisionProfileRule {
    List<String> check(PendingProvisionProfile item);
}

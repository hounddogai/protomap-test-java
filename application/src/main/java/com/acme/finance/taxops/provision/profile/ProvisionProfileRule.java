package com.acme.finance.taxops.provision.profile;

import java.util.List;

/** A rule a provision profile must pass. Check returns its problems, or none. */
public interface ProvisionProfileRule {
    List<String> check(ProvisionProfile item);
}

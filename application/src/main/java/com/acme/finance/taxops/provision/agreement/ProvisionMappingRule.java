package com.acme.finance.taxops.provision.agreement;

import java.util.List;

/** A rule a provision mapping must pass. Check returns its problems, or none. */
public interface ProvisionMappingRule {
    List<String> check(ProvisionMapping item);
}

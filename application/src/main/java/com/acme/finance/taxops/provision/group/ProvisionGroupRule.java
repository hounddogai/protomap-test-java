package com.acme.finance.taxops.provision.group;

import java.util.List;

/** A rule a provision group must pass. Check returns its problems, or none. */
public interface ProvisionGroupRule {
    List<String> check(ProvisionGroup item);
}

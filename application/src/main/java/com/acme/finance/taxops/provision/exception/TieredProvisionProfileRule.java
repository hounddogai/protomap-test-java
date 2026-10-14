package com.acme.finance.taxops.provision.exception;

import java.util.List;

/** A rule a tiered provision profile must pass. Check returns its problems, or none. */
public interface TieredProvisionProfileRule {
    List<String> check(TieredProvisionProfile item);
}

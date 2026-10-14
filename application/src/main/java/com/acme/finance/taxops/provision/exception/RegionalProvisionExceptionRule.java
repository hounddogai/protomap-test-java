package com.acme.finance.taxops.provision.exception;

import java.util.List;

/** A rule a regional provision exception must pass. Check returns its problems, or none. */
public interface RegionalProvisionExceptionRule {
    List<String> check(RegionalProvisionException item);
}

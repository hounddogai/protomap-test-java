package com.acme.finance.taxops.provision.provisionexception;

import java.util.List;

/** A rule a capped provision exception must pass. Check returns its problems, or none. */
public interface CappedProvisionExceptionRule {
    List<String> check(CappedProvisionException item);
}

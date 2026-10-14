package com.acme.finance.taxops.provision.request;

import java.util.List;

/** A rule a provision request must pass. Check returns its problems, or none. */
public interface ProvisionRequestRule {
    List<String> check(ProvisionRequest item);
}

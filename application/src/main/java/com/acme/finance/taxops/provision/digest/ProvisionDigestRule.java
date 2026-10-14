package com.acme.finance.taxops.provision.digest;

import java.util.List;

/** A rule a provision digest must pass. Check returns its problems, or none. */
public interface ProvisionDigestRule {
    List<String> check(ProvisionDigest item);
}

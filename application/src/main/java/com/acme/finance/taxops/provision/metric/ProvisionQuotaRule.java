package com.acme.finance.taxops.provision.metric;

import java.util.List;

/** A rule a provision quota must pass. Check returns its problems, or none. */
public interface ProvisionQuotaRule {
    List<String> check(ProvisionQuota item);
}

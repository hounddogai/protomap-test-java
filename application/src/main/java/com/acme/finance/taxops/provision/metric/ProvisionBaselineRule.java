package com.acme.finance.taxops.provision.metric;

import java.util.List;

/** A rule a provision baseline must pass. Check returns its problems, or none. */
public interface ProvisionBaselineRule {
    List<String> check(ProvisionBaseline item);
}

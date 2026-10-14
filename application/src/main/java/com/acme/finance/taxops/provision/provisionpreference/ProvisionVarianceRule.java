package com.acme.finance.taxops.provision.provisionpreference;

import java.util.List;

/** A rule a provision variance must pass. Check returns its problems, or none. */
public interface ProvisionVarianceRule {
    List<String> check(ProvisionVariance item);
}

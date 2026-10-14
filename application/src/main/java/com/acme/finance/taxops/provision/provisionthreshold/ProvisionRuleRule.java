package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.List;

/** A rule a provision rule must pass. Check returns its problems, or none. */
public interface ProvisionRuleRule {
    List<String> check(ProvisionRule item);
}

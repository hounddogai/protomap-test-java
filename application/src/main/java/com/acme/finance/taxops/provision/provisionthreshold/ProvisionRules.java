package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.ArrayList;
import java.util.HashMap;

public final class ProvisionRules {
    private ProvisionRules() {}

    /** Starts a provision rule in status new. */
    public static ProvisionRule newProvisionRule(String code, String label) {
        return new ProvisionRule(code, label, 0.0, new HashMap<>(), "", new ArrayList<>(), ProvisionRuleStatus.NEW);
    }
}

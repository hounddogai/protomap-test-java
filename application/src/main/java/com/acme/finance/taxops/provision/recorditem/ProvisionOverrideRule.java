package com.acme.finance.taxops.provision.recorditem;

import java.util.List;

/** A rule a provision override must pass. Check returns its problems, or none. */
public interface ProvisionOverrideRule {
    List<String> check(ProvisionOverride item);
}

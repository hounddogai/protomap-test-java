package com.acme.finance.taxops.provision.provisionprofile;

import java.util.List;

/** A rule a provision adjustment must pass. Check returns its problems, or none. */
public interface ProvisionAdjustmentRule {
    List<String> check(ProvisionAdjustment item);
}

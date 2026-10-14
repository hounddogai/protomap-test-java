package com.acme.finance.taxops.provision.provisionsummary;

import java.util.List;

/** A rule a provision slot must pass. Check returns its problems, or none. */
public interface ProvisionSlotRule {
    List<String> check(ProvisionSlot item);
}

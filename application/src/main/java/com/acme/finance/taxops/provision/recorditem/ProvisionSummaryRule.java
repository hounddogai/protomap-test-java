package com.acme.finance.taxops.provision.recorditem;

import java.util.List;

/** A rule a provision summary must pass. Check returns its problems, or none. */
public interface ProvisionSummaryRule {
    List<String> check(ProvisionSummary item);
}

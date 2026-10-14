package com.acme.finance.taxops.provision.summary;

import java.util.List;

/** A rule a strict provision summary must pass. Check returns its problems, or none. */
public interface StrictProvisionSummaryRule {
    List<String> check(StrictProvisionSummary item);
}

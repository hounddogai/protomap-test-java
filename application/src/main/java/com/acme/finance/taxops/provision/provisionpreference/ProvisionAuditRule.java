package com.acme.finance.taxops.provision.provisionpreference;

import java.util.List;

/** A rule a provision audit must pass. Check returns its problems, or none. */
public interface ProvisionAuditRule {
    List<String> check(ProvisionAudit item);
}

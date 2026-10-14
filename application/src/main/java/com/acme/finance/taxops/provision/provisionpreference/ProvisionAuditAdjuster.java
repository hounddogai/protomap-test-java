package com.acme.finance.taxops.provision.provisionpreference;

/** One step of the provision audit calculation. */
public interface ProvisionAuditAdjuster {
    String describe();

    double adjust(ProvisionAudit item, double value);
}

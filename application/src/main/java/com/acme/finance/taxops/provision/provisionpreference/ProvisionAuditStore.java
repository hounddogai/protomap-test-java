package com.acme.finance.taxops.provision.provisionpreference;

import java.util.List;
import java.util.Optional;

/** Keeps provision audits by code. */
public interface ProvisionAuditStore {
    Optional<ProvisionAudit> find(String code);

    void save(ProvisionAudit item);

    boolean remove(String code);

    List<ProvisionAudit> list();
}

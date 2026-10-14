package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.List;
import java.util.Optional;

/** Keeps nexus audits by code. */
public interface NexusAuditStore {
    Optional<NexusAudit> find(String code);

    void save(NexusAudit item);

    boolean remove(String code);

    List<NexusAudit> list();
}

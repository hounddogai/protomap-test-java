package com.acme.finance.taxops.nexus.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps primary nexus quotas by code. */
public interface PrimaryNexusQuotaStore {
    Optional<PrimaryNexusQuota> find(String code);

    void save(PrimaryNexusQuota item);

    boolean remove(String code);

    List<PrimaryNexusQuota> list();
}

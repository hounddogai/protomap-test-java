package com.acme.finance.taxops.filing.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps filing quotas by code. */
public interface FilingQuotaStore {
    Optional<FilingQuota> find(String code);

    void save(FilingQuota item);

    boolean remove(String code);

    List<FilingQuota> list();
}

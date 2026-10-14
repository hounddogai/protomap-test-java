package com.acme.finance.regreport.validation.quota;

import java.util.List;
import java.util.Optional;

/** Keeps validation quotas by code. */
public interface ValidationQuotaStore {
    Optional<ValidationQuota> find(String code);

    void save(ValidationQuota item);

    boolean remove(String code);

    List<ValidationQuota> list();
}

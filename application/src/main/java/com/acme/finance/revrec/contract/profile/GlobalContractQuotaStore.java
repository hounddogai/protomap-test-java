package com.acme.finance.revrec.contract.profile;

import java.util.List;
import java.util.Optional;

/** Keeps global contract quotas by code. */
public interface GlobalContractQuotaStore {
    Optional<GlobalContractQuota> find(String code);

    void save(GlobalContractQuota item);

    boolean remove(String code);

    List<GlobalContractQuota> list();
}

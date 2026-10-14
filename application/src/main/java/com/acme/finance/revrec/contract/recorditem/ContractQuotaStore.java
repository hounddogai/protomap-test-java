package com.acme.finance.revrec.contract.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps contract quotas by code. */
public interface ContractQuotaStore {
    Optional<ContractQuota> find(String code);

    void save(ContractQuota item);

    boolean remove(String code);

    List<ContractQuota> list();
}

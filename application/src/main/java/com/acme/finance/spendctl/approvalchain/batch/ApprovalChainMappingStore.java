package com.acme.finance.spendctl.approvalchain.batch;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain mappings by code. */
public interface ApprovalChainMappingStore {
    Optional<ApprovalChainMapping> find(String code);

    void save(ApprovalChainMapping item);

    boolean remove(String code);

    List<ApprovalChainMapping> list();
}

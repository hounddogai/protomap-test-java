package com.acme.finance.spendctl.approvalchain.quota;

import java.util.List;
import java.util.Optional;

/** Keeps global approval chain allocations by code. */
public interface GlobalApprovalChainAllocationStore {
    Optional<GlobalApprovalChainAllocation> find(String code);

    void save(GlobalApprovalChainAllocation item);

    boolean remove(String code);

    List<GlobalApprovalChainAllocation> list();
}

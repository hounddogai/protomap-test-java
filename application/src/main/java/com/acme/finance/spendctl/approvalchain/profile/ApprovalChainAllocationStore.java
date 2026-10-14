package com.acme.finance.spendctl.approvalchain.profile;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain allocations by code. */
public interface ApprovalChainAllocationStore {
    Optional<ApprovalChainAllocation> find(String code);

    void save(ApprovalChainAllocation item);

    boolean remove(String code);

    List<ApprovalChainAllocation> list();
}

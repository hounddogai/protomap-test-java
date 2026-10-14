package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps weighted approval chain claims by code. */
public interface WeightedApprovalChainClaimStore {
    Optional<WeightedApprovalChainClaim> find(String code);

    void save(WeightedApprovalChainClaim item);

    boolean remove(String code);

    List<WeightedApprovalChainClaim> list();
}

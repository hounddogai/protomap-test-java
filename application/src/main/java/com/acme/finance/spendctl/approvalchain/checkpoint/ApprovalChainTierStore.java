package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain tiers by code. */
public interface ApprovalChainTierStore {
    Optional<ApprovalChainTier> find(String code);

    void save(ApprovalChainTier item);

    boolean remove(String code);

    List<ApprovalChainTier> list();
}

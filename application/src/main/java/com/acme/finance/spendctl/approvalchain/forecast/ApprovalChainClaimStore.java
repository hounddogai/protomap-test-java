package com.acme.finance.spendctl.approvalchain.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain claims by code. */
public interface ApprovalChainClaimStore {
    Optional<ApprovalChainClaim> find(String code);

    void save(ApprovalChainClaim item);

    boolean remove(String code);

    List<ApprovalChainClaim> list();
}

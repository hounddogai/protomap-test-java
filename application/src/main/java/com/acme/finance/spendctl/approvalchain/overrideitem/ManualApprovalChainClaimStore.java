package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps manual approval chain claims by code. */
public interface ManualApprovalChainClaimStore {
    Optional<ManualApprovalChainClaim> find(String code);

    void save(ManualApprovalChainClaim item);

    boolean remove(String code);

    List<ManualApprovalChainClaim> list();
}

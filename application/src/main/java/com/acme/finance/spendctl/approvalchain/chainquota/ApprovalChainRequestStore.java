package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain requests by code. */
public interface ApprovalChainRequestStore {
    Optional<ApprovalChainRequest> find(String code);

    void save(ApprovalChainRequest item);

    boolean remove(String code);

    List<ApprovalChainRequest> list();
}

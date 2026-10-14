package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.List;
import java.util.Optional;

/** Keeps tiered approval chain drafts by code. */
public interface TieredApprovalChainDraftStore {
    Optional<TieredApprovalChainDraft> find(String code);

    void save(TieredApprovalChainDraft item);

    boolean remove(String code);

    List<TieredApprovalChainDraft> list();
}

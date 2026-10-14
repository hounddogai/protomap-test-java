package com.acme.finance.spendctl.approvalchain.chainquota;

import java.util.List;
import java.util.Optional;

/** Keeps capped approval chain summaries by code. */
public interface CappedApprovalChainSummaryStore {
    Optional<CappedApprovalChainSummary> find(String code);

    void save(CappedApprovalChainSummary item);

    boolean remove(String code);

    List<CappedApprovalChainSummary> list();
}

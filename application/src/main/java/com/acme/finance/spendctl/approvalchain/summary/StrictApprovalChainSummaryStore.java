package com.acme.finance.spendctl.approvalchain.summary;

import java.util.List;
import java.util.Optional;

/** Keeps strict approval chain summaries by code. */
public interface StrictApprovalChainSummaryStore {
    Optional<StrictApprovalChainSummary> find(String code);

    void save(StrictApprovalChainSummary item);

    boolean remove(String code);

    List<StrictApprovalChainSummary> list();
}

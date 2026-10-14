package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain summaries by code. */
public interface ApprovalChainSummaryStore {
    Optional<ApprovalChainSummary> find(String code);

    void save(ApprovalChainSummary item);

    boolean remove(String code);

    List<ApprovalChainSummary> list();
}

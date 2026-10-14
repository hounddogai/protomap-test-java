package com.acme.finance.spendctl.approvalchain.review;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain segments by code. */
public interface ApprovalChainSegmentStore {
    Optional<ApprovalChainSegment> find(String code);

    void save(ApprovalChainSegment item);

    boolean remove(String code);

    List<ApprovalChainSegment> list();
}

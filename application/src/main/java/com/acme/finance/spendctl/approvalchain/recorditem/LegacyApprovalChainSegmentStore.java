package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps legacy approval chain segments by code. */
public interface LegacyApprovalChainSegmentStore {
    Optional<LegacyApprovalChainSegment> find(String code);

    void save(LegacyApprovalChainSegment item);

    boolean remove(String code);

    List<LegacyApprovalChainSegment> list();
}

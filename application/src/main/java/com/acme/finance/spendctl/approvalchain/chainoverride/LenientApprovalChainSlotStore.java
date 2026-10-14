package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.List;
import java.util.Optional;

/** Keeps lenient approval chain slots by code. */
public interface LenientApprovalChainSlotStore {
    Optional<LenientApprovalChainSlot> find(String code);

    void save(LenientApprovalChainSlot item);

    boolean remove(String code);

    List<LenientApprovalChainSlot> list();
}

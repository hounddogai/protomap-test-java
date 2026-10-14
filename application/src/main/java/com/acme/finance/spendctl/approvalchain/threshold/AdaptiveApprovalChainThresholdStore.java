package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive approval chain thresholds by code. */
public interface AdaptiveApprovalChainThresholdStore {
    Optional<AdaptiveApprovalChainThreshold> find(String code);

    void save(AdaptiveApprovalChainThreshold item);

    boolean remove(String code);

    List<AdaptiveApprovalChainThreshold> list();
}

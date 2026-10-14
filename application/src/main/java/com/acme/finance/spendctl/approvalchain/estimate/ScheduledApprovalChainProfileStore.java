package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled approval chain profiles by code. */
public interface ScheduledApprovalChainProfileStore {
    Optional<ScheduledApprovalChainProfile> find(String code);

    void save(ScheduledApprovalChainProfile item);

    boolean remove(String code);

    List<ScheduledApprovalChainProfile> list();
}

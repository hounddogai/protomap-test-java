package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled approval chain overrides by code. */
public interface ScheduledApprovalChainOverrideStore {
    Optional<ScheduledApprovalChainOverride> find(String code);

    void save(ScheduledApprovalChainOverride item);

    boolean remove(String code);

    List<ScheduledApprovalChainOverride> list();
}

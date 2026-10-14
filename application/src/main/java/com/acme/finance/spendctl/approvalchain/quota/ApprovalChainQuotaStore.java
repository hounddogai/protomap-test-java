package com.acme.finance.spendctl.approvalchain.quota;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain quotas by code. */
public interface ApprovalChainQuotaStore {
    Optional<ApprovalChainQuota> find(String code);

    void save(ApprovalChainQuota item);

    boolean remove(String code);

    List<ApprovalChainQuota> list();
}

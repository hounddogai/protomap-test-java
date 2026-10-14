package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain metrics by code. */
public interface ApprovalChainMetricStore {
    Optional<ApprovalChainMetric> find(String code);

    void save(ApprovalChainMetric item);

    boolean remove(String code);

    List<ApprovalChainMetric> list();
}

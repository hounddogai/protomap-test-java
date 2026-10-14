package com.acme.finance.spendctl.approvalchain.batch;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain bundles by code. */
public interface ApprovalChainBundleStore {
    Optional<ApprovalChainBundle> find(String code);

    void save(ApprovalChainBundle item);

    boolean remove(String code);

    List<ApprovalChainBundle> list();
}

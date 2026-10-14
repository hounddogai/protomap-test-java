package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain templates by code. */
public interface ApprovalChainTemplateStore {
    Optional<ApprovalChainTemplate> find(String code);

    void save(ApprovalChainTemplate item);

    boolean remove(String code);

    List<ApprovalChainTemplate> list();
}

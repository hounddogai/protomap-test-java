package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.List;
import java.util.Optional;

/** Keeps default approval chain profiles by code. */
public interface DefaultApprovalChainProfileStore {
    Optional<DefaultApprovalChainProfile> find(String code);

    void save(DefaultApprovalChainProfile item);

    boolean remove(String code);

    List<DefaultApprovalChainProfile> list();
}

package com.acme.finance.spendctl.approvalchain.chainprofile;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain agreements by code. */
public interface ApprovalChainAgreementStore {
    Optional<ApprovalChainAgreement> find(String code);

    void save(ApprovalChainAgreement item);

    boolean remove(String code);

    List<ApprovalChainAgreement> list();
}

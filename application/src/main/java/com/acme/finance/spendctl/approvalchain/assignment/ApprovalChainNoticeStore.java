package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain notices by code. */
public interface ApprovalChainNoticeStore {
    Optional<ApprovalChainNotice> find(String code);

    void save(ApprovalChainNotice item);

    boolean remove(String code);

    List<ApprovalChainNotice> list();
}

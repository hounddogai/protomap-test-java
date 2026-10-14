package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain records by code. */
public interface ApprovalChainRecordStore {
    Optional<ApprovalChainRecord> find(String code);

    void save(ApprovalChainRecord item);

    boolean remove(String code);

    List<ApprovalChainRecord> list();
}

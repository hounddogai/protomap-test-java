package com.acme.finance.spendctl.approvalchain.request;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain schedules by code. */
public interface ApprovalChainScheduleStore {
    Optional<ApprovalChainSchedule> find(String code);

    void save(ApprovalChainSchedule item);

    boolean remove(String code);

    List<ApprovalChainSchedule> list();
}

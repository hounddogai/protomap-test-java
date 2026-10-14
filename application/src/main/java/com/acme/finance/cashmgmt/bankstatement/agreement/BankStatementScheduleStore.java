package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement schedules by code. */
public interface BankStatementScheduleStore {
    Optional<BankStatementSchedule> find(String code);

    void save(BankStatementSchedule item);

    boolean remove(String code);

    List<BankStatementSchedule> list();
}

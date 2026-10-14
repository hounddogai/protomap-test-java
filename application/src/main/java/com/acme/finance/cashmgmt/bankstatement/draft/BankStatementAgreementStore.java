package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement agreements by code. */
public interface BankStatementAgreementStore {
    Optional<BankStatementAgreement> find(String code);

    void save(BankStatementAgreement item);

    boolean remove(String code);

    List<BankStatementAgreement> list();
}

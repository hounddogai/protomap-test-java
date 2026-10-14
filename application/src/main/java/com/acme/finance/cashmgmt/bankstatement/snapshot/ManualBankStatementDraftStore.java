package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps manual bank statement drafts by code. */
public interface ManualBankStatementDraftStore {
    Optional<ManualBankStatementDraft> find(String code);

    void save(ManualBankStatementDraft item);

    boolean remove(String code);

    List<ManualBankStatementDraft> list();
}

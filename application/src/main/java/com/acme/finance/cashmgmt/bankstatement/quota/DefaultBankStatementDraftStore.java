package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.List;
import java.util.Optional;

/** Keeps default bank statement drafts by code. */
public interface DefaultBankStatementDraftStore {
    Optional<DefaultBankStatementDraft> find(String code);

    void save(DefaultBankStatementDraft item);

    boolean remove(String code);

    List<DefaultBankStatementDraft> list();
}

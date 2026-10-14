package com.acme.finance.cashmgmt.bankstatement.claim;

import java.util.List;
import java.util.Optional;

/** Keeps capped bank statement drafts by code. */
public interface CappedBankStatementDraftStore {
    Optional<CappedBankStatementDraft> find(String code);

    void save(CappedBankStatementDraft item);

    boolean remove(String code);

    List<CappedBankStatementDraft> list();
}

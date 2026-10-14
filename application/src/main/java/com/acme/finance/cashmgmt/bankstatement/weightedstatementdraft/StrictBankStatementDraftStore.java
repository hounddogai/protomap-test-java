package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.List;
import java.util.Optional;

/** Keeps strict bank statement drafts by code. */
public interface StrictBankStatementDraftStore {
    Optional<StrictBankStatementDraft> find(String code);

    void save(StrictBankStatementDraft item);

    boolean remove(String code);

    List<StrictBankStatementDraft> list();
}

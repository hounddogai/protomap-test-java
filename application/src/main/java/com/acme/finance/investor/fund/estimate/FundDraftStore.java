package com.acme.finance.investor.fund.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps fund drafts by code. */
public interface FundDraftStore {
    Optional<FundDraft> find(String code);

    void save(FundDraft item);

    boolean remove(String code);

    List<FundDraft> list();
}

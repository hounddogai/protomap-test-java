package com.acme.finance.taxops.withholding.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps withholding drafts by code. */
public interface WithholdingDraftStore {
    Optional<WithholdingDraft> find(String code);

    void save(WithholdingDraft item);

    boolean remove(String code);

    List<WithholdingDraft> list();
}

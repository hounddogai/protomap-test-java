package com.acme.finance.regreport.validation.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps fallback validation drafts by code. */
public interface FallbackValidationDraftStore {
    Optional<FallbackValidationDraft> find(String code);

    void save(FallbackValidationDraft item);

    boolean remove(String code);

    List<FallbackValidationDraft> list();
}

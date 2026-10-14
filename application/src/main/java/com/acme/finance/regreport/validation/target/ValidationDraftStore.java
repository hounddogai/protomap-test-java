package com.acme.finance.regreport.validation.target;

import java.util.List;
import java.util.Optional;

/** Keeps validation drafts by code. */
public interface ValidationDraftStore {
    Optional<ValidationDraft> find(String code);

    void save(ValidationDraft item);

    boolean remove(String code);

    List<ValidationDraft> list();
}

package com.acme.finance.regreport.template.draft;

import java.util.List;
import java.util.Optional;

/** Keeps template drafts by code. */
public interface TemplateDraftStore {
    Optional<TemplateDraft> find(String code);

    void save(TemplateDraft item);

    boolean remove(String code);

    List<TemplateDraft> list();
}

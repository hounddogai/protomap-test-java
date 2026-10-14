package com.acme.finance.regreport.template.policy;

import java.util.List;
import java.util.Optional;

/** Keeps pending template drafts by code. */
public interface PendingTemplateDraftStore {
    Optional<PendingTemplateDraft> find(String code);

    void save(PendingTemplateDraft item);

    boolean remove(String code);

    List<PendingTemplateDraft> list();
}

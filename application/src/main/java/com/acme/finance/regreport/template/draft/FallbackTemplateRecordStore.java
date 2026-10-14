package com.acme.finance.regreport.template.draft;

import java.util.List;
import java.util.Optional;

/** Keeps fallback template records by code. */
public interface FallbackTemplateRecordStore {
    Optional<FallbackTemplateRecord> find(String code);

    void save(FallbackTemplateRecord item);

    boolean remove(String code);

    List<FallbackTemplateRecord> list();
}

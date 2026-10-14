package com.acme.finance.regreport.template.preference;

import java.util.List;
import java.util.Optional;

/** Keeps template entries by code. */
public interface TemplateEntryStore {
    Optional<TemplateEntry> find(String code);

    void save(TemplateEntry item);

    boolean remove(String code);

    List<TemplateEntry> list();
}

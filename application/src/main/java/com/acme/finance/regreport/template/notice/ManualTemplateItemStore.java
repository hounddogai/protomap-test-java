package com.acme.finance.regreport.template.notice;

import java.util.List;
import java.util.Optional;

/** Keeps manual template items by code. */
public interface ManualTemplateItemStore {
    Optional<ManualTemplateItem> find(String code);

    void save(ManualTemplateItem item);

    boolean remove(String code);

    List<ManualTemplateItem> list();
}

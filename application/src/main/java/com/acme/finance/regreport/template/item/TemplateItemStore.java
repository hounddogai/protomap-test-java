package com.acme.finance.regreport.template.item;

import java.util.List;
import java.util.Optional;

/** Keeps template items by code. */
public interface TemplateItemStore {
    Optional<TemplateItem> find(String code);

    void save(TemplateItem item);

    boolean remove(String code);

    List<TemplateItem> list();
}

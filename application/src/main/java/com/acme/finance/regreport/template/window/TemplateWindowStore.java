package com.acme.finance.regreport.template.window;

import java.util.List;
import java.util.Optional;

/** Keeps template windows by code. */
public interface TemplateWindowStore {
    Optional<TemplateWindow> find(String code);

    void save(TemplateWindow item);

    boolean remove(String code);

    List<TemplateWindow> list();
}

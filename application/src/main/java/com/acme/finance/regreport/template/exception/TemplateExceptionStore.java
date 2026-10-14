package com.acme.finance.regreport.template.exception;

import java.util.List;
import java.util.Optional;

/** Keeps template exceptions by code. */
public interface TemplateExceptionStore {
    Optional<TemplateException> find(String code);

    void save(TemplateException item);

    boolean remove(String code);

    List<TemplateException> list();
}

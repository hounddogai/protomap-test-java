package com.acme.finance.regreport.template.templateaudit;

import java.util.List;
import java.util.Optional;

/** Keeps template requests by code. */
public interface TemplateRequestStore {
    Optional<TemplateRequest> find(String code);

    void save(TemplateRequest item);

    boolean remove(String code);

    List<TemplateRequest> list();
}

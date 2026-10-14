package com.acme.finance.regreport.template.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps template targets by code. */
public interface TemplateTargetStore {
    Optional<TemplateTarget> find(String code);

    void save(TemplateTarget item);

    boolean remove(String code);

    List<TemplateTarget> list();
}

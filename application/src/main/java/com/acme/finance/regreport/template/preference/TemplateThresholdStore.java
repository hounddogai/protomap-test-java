package com.acme.finance.regreport.template.preference;

import java.util.List;
import java.util.Optional;

/** Keeps template thresholds by code. */
public interface TemplateThresholdStore {
    Optional<TemplateThreshold> find(String code);

    void save(TemplateThreshold item);

    boolean remove(String code);

    List<TemplateThreshold> list();
}

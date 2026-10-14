package com.acme.finance.regreport.template.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps template metrics by code. */
public interface TemplateMetricStore {
    Optional<TemplateMetric> find(String code);

    void save(TemplateMetric item);

    boolean remove(String code);

    List<TemplateMetric> list();
}

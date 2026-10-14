package com.acme.finance.regreport.template.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps capped template metrics by code. */
public interface CappedTemplateMetricStore {
    Optional<CappedTemplateMetric> find(String code);

    void save(CappedTemplateMetric item);

    boolean remove(String code);

    List<CappedTemplateMetric> list();
}

package com.acme.finance.regreport.template.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive template estimates by code. */
public interface AdaptiveTemplateEstimateStore {
    Optional<AdaptiveTemplateEstimate> find(String code);

    void save(AdaptiveTemplateEstimate item);

    boolean remove(String code);

    List<AdaptiveTemplateEstimate> list();
}

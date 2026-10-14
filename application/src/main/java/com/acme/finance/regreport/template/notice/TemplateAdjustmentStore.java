package com.acme.finance.regreport.template.notice;

import java.util.List;
import java.util.Optional;

/** Keeps template adjustments by code. */
public interface TemplateAdjustmentStore {
    Optional<TemplateAdjustment> find(String code);

    void save(TemplateAdjustment item);

    boolean remove(String code);

    List<TemplateAdjustment> list();
}

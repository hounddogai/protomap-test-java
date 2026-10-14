package com.acme.finance.regreport.template.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps template reviews by code. */
public interface TemplateReviewStore {
    Optional<TemplateReview> find(String code);

    void save(TemplateReview item);

    boolean remove(String code);

    List<TemplateReview> list();
}

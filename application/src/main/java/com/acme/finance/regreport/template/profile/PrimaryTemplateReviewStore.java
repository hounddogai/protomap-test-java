package com.acme.finance.regreport.template.profile;

import java.util.List;
import java.util.Optional;

/** Keeps primary template reviews by code. */
public interface PrimaryTemplateReviewStore {
    Optional<PrimaryTemplateReview> find(String code);

    void save(PrimaryTemplateReview item);

    boolean remove(String code);

    List<PrimaryTemplateReview> list();
}

package com.acme.finance.regreport.submission.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps submission templates by code. */
public interface SubmissionTemplateStore {
    Optional<SubmissionTemplate> find(String code);

    void save(SubmissionTemplate item);

    boolean remove(String code);

    List<SubmissionTemplate> list();
}

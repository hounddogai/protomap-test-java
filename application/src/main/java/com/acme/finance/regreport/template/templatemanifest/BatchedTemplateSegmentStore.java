package com.acme.finance.regreport.template.templatemanifest;

import java.util.List;
import java.util.Optional;

/** Keeps batched template segments by code. */
public interface BatchedTemplateSegmentStore {
    Optional<BatchedTemplateSegment> find(String code);

    void save(BatchedTemplateSegment item);

    boolean remove(String code);

    List<BatchedTemplateSegment> list();
}

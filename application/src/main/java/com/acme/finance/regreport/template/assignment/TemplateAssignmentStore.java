package com.acme.finance.regreport.template.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps template assignments by code. */
public interface TemplateAssignmentStore {
    Optional<TemplateAssignment> find(String code);

    void save(TemplateAssignment item);

    boolean remove(String code);

    List<TemplateAssignment> list();
}

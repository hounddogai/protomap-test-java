package com.acme.finance.regreport.template.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps template milestones by code. */
public interface TemplateMilestoneStore {
    Optional<TemplateMilestone> find(String code);

    void save(TemplateMilestone item);

    boolean remove(String code);

    List<TemplateMilestone> list();
}

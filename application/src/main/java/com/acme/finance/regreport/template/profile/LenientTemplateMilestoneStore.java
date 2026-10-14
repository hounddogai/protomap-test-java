package com.acme.finance.regreport.template.profile;

import java.util.List;
import java.util.Optional;

/** Keeps lenient template milestones by code. */
public interface LenientTemplateMilestoneStore {
    Optional<LenientTemplateMilestone> find(String code);

    void save(LenientTemplateMilestone item);

    boolean remove(String code);

    List<LenientTemplateMilestone> list();
}

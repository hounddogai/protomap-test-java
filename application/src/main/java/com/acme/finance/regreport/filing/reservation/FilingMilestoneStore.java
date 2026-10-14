package com.acme.finance.regreport.filing.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps filing milestones by code. */
public interface FilingMilestoneStore {
    Optional<FilingMilestone> find(String code);

    void save(FilingMilestone item);

    boolean remove(String code);

    List<FilingMilestone> list();
}

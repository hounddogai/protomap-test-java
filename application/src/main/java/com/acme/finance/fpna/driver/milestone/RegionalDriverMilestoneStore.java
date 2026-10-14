package com.acme.finance.fpna.driver.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps regional driver milestones by code. */
public interface RegionalDriverMilestoneStore {
    Optional<RegionalDriverMilestone> find(String code);

    void save(RegionalDriverMilestone item);

    boolean remove(String code);

    List<RegionalDriverMilestone> list();
}

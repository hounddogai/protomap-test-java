package com.acme.finance.fpna.driver.driverrule;

import java.util.List;
import java.util.Optional;

/** Keeps driver milestones by code. */
public interface DriverMilestoneStore {
    Optional<DriverMilestone> find(String code);

    void save(DriverMilestone item);

    boolean remove(String code);

    List<DriverMilestone> list();
}

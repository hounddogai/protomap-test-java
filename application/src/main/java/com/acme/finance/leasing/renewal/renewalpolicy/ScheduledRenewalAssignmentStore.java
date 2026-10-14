package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled renewal assignments by code. */
public interface ScheduledRenewalAssignmentStore {
    Optional<ScheduledRenewalAssignment> find(String code);

    void save(ScheduledRenewalAssignment item);

    boolean remove(String code);

    List<ScheduledRenewalAssignment> list();
}

package com.acme.finance.taxops.provision.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps provision schedules by code. */
public interface ProvisionScheduleStore {
    Optional<ProvisionSchedule> find(String code);

    void save(ProvisionSchedule item);

    boolean remove(String code);

    List<ProvisionSchedule> list();
}

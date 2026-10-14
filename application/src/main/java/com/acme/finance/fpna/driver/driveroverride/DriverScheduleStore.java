package com.acme.finance.fpna.driver.driveroverride;

import java.util.List;
import java.util.Optional;

/** Keeps driver schedules by code. */
public interface DriverScheduleStore {
    Optional<DriverSchedule> find(String code);

    void save(DriverSchedule item);

    boolean remove(String code);

    List<DriverSchedule> list();
}

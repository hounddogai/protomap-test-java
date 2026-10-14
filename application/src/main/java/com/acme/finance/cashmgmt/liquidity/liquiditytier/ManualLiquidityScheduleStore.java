package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import java.util.List;
import java.util.Optional;

/** Keeps manual liquidity schedules by code. */
public interface ManualLiquidityScheduleStore {
    Optional<ManualLiquiditySchedule> find(String code);

    void save(ManualLiquiditySchedule item);

    boolean remove(String code);

    List<ManualLiquiditySchedule> list();
}

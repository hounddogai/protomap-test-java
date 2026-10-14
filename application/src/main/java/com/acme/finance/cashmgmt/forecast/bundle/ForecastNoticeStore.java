package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps forecast notices by code. */
public interface ForecastNoticeStore {
    Optional<ForecastNotice> find(String code);

    void save(ForecastNotice item);

    boolean remove(String code);

    List<ForecastNotice> list();
}

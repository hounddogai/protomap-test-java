package com.acme.finance.fpna.scenario.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps rolling scenario notices by code. */
public interface RollingScenarioNoticeStore {
    Optional<RollingScenarioNotice> find(String code);

    void save(RollingScenarioNotice item);

    boolean remove(String code);

    List<RollingScenarioNotice> list();
}

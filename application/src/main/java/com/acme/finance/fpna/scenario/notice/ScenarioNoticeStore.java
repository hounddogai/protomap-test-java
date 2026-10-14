package com.acme.finance.fpna.scenario.notice;

import java.util.List;
import java.util.Optional;

/** Keeps scenario notices by code. */
public interface ScenarioNoticeStore {
    Optional<ScenarioNotice> find(String code);

    void save(ScenarioNotice item);

    boolean remove(String code);

    List<ScenarioNotice> list();
}

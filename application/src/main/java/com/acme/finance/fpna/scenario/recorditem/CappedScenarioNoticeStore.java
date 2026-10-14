package com.acme.finance.fpna.scenario.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps capped scenario notices by code. */
public interface CappedScenarioNoticeStore {
    Optional<CappedScenarioNotice> find(String code);

    void save(CappedScenarioNotice item);

    boolean remove(String code);

    List<CappedScenarioNotice> list();
}

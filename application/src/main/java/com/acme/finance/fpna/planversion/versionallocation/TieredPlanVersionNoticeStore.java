package com.acme.finance.fpna.planversion.versionallocation;

import java.util.List;
import java.util.Optional;

/** Keeps tiered plan version notices by code. */
public interface TieredPlanVersionNoticeStore {
    Optional<TieredPlanVersionNotice> find(String code);

    void save(TieredPlanVersionNotice item);

    boolean remove(String code);

    List<TieredPlanVersionNotice> list();
}

package com.acme.finance.fpna.planversion.item;

import java.util.List;
import java.util.Optional;

/** Keeps legacy plan version drafts by code. */
public interface LegacyPlanVersionDraftStore {
    Optional<LegacyPlanVersionDraft> find(String code);

    void save(LegacyPlanVersionDraft item);

    boolean remove(String code);

    List<LegacyPlanVersionDraft> list();
}

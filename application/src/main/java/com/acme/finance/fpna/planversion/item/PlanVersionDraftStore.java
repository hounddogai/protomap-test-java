package com.acme.finance.fpna.planversion.item;

import java.util.List;
import java.util.Optional;

/** Keeps plan version drafts by code. */
public interface PlanVersionDraftStore {
    Optional<PlanVersionDraft> find(String code);

    void save(PlanVersionDraft item);

    boolean remove(String code);

    List<PlanVersionDraft> list();
}

package com.acme.finance.fpna.headcountplan.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan drafts by code. */
public interface HeadcountPlanDraftStore {
    Optional<HeadcountPlanDraft> find(String code);

    void save(HeadcountPlanDraft item);

    boolean remove(String code);

    List<HeadcountPlanDraft> list();
}

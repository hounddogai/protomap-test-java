package com.acme.finance.credit.creditline.score;

import java.util.List;
import java.util.Optional;

/** Keeps legacy credit line assignments by code. */
public interface LegacyCreditLineAssignmentStore {
    Optional<LegacyCreditLineAssignment> find(String code);

    void save(LegacyCreditLineAssignment item);

    boolean remove(String code);

    List<LegacyCreditLineAssignment> list();
}

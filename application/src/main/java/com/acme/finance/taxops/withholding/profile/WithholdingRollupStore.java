package com.acme.finance.taxops.withholding.profile;

import java.util.List;
import java.util.Optional;

/** Keeps withholding rollups by code. */
public interface WithholdingRollupStore {
    Optional<WithholdingRollup> find(String code);

    void save(WithholdingRollup item);

    boolean remove(String code);

    List<WithholdingRollup> list();
}

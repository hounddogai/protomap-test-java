package com.acme.finance.taxops.withholding.profile;

import java.util.List;
import java.util.Optional;

/** Keeps strict withholding profiles by code. */
public interface StrictWithholdingProfileStore {
    Optional<StrictWithholdingProfile> find(String code);

    void save(StrictWithholdingProfile item);

    boolean remove(String code);

    List<StrictWithholdingProfile> list();
}

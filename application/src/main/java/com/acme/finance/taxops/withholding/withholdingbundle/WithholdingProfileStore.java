package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.List;
import java.util.Optional;

/** Keeps withholding profiles by code. */
public interface WithholdingProfileStore {
    Optional<WithholdingProfile> find(String code);

    void save(WithholdingProfile item);

    boolean remove(String code);

    List<WithholdingProfile> list();
}

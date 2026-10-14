package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.List;
import java.util.Optional;

/** Keeps withholding digests by code. */
public interface WithholdingDigestStore {
    Optional<WithholdingDigest> find(String code);

    void save(WithholdingDigest item);

    boolean remove(String code);

    List<WithholdingDigest> list();
}

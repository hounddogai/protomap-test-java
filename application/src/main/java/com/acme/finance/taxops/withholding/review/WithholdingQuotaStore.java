package com.acme.finance.taxops.withholding.review;

import java.util.List;
import java.util.Optional;

/** Keeps withholding quotas by code. */
public interface WithholdingQuotaStore {
    Optional<WithholdingQuota> find(String code);

    void save(WithholdingQuota item);

    boolean remove(String code);

    List<WithholdingQuota> list();
}

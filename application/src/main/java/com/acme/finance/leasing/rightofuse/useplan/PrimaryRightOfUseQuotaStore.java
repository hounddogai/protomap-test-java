package com.acme.finance.leasing.rightofuse.useplan;

import java.util.List;
import java.util.Optional;

/** Keeps primary right of use quotas by code. */
public interface PrimaryRightOfUseQuotaStore {
    Optional<PrimaryRightOfUseQuota> find(String code);

    void save(PrimaryRightOfUseQuota item);

    boolean remove(String code);

    List<PrimaryRightOfUseQuota> list();
}

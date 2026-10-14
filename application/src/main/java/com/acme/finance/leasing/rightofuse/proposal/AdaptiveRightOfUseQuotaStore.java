package com.acme.finance.leasing.rightofuse.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive right of use quotas by code. */
public interface AdaptiveRightOfUseQuotaStore {
    Optional<AdaptiveRightOfUseQuota> find(String code);

    void save(AdaptiveRightOfUseQuota item);

    boolean remove(String code);

    List<AdaptiveRightOfUseQuota> list();
}

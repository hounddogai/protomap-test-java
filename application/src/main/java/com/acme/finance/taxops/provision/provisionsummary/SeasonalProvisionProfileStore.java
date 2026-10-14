package com.acme.finance.taxops.provision.provisionsummary;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal provision profiles by code. */
public interface SeasonalProvisionProfileStore {
    Optional<SeasonalProvisionProfile> find(String code);

    void save(SeasonalProvisionProfile item);

    boolean remove(String code);

    List<SeasonalProvisionProfile> list();
}

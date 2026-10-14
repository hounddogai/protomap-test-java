package com.acme.finance.investor.fund.tier;

import java.util.List;
import java.util.Optional;

/** Keeps fund manifests by code. */
public interface FundManifestStore {
    Optional<FundManifest> find(String code);

    void save(FundManifest item);

    boolean remove(String code);

    List<FundManifest> list();
}

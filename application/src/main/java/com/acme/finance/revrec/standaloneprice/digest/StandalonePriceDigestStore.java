package com.acme.finance.revrec.standaloneprice.digest;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price digests by code. */
public interface StandalonePriceDigestStore {
    Optional<StandalonePriceDigest> find(String code);

    void save(StandalonePriceDigest item);

    boolean remove(String code);

    List<StandalonePriceDigest> list();
}

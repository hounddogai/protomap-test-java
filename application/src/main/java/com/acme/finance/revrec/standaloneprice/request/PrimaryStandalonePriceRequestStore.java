package com.acme.finance.revrec.standaloneprice.request;

import java.util.List;
import java.util.Optional;

/** Keeps primary standalone price requests by code. */
public interface PrimaryStandalonePriceRequestStore {
    Optional<PrimaryStandalonePriceRequest> find(String code);

    void save(PrimaryStandalonePriceRequest item);

    boolean remove(String code);

    List<PrimaryStandalonePriceRequest> list();
}

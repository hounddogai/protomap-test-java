package com.acme.finance.investor.capitalcall.request;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal capital call requests by code. */
public interface SeasonalCapitalCallRequestStore {
    Optional<SeasonalCapitalCallRequest> find(String code);

    void save(SeasonalCapitalCallRequest item);

    boolean remove(String code);

    List<SeasonalCapitalCallRequest> list();
}

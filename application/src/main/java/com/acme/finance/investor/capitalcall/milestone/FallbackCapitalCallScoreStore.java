package com.acme.finance.investor.capitalcall.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps fallback capital call scores by code. */
public interface FallbackCapitalCallScoreStore {
    Optional<FallbackCapitalCallScore> find(String code);

    void save(FallbackCapitalCallScore item);

    boolean remove(String code);

    List<FallbackCapitalCallScore> list();
}

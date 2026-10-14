package com.acme.finance.spendctl.receipt.score;

import java.util.List;
import java.util.Optional;

/** Keeps capped receipt scores by code. */
public interface CappedReceiptScoreStore {
    Optional<CappedReceiptScore> find(String code);

    void save(CappedReceiptScore item);

    boolean remove(String code);

    List<CappedReceiptScore> list();
}

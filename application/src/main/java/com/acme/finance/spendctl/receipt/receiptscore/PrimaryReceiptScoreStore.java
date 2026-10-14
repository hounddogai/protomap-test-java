package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.List;
import java.util.Optional;

/** Keeps primary receipt scores by code. */
public interface PrimaryReceiptScoreStore {
    Optional<PrimaryReceiptScore> find(String code);

    void save(PrimaryReceiptScore item);

    boolean remove(String code);

    List<PrimaryReceiptScore> list();
}

package com.acme.finance.taxops.withholding.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps withholding scores by code. */
public interface WithholdingScoreStore {
    Optional<WithholdingScore> find(String code);

    void save(WithholdingScore item);

    boolean remove(String code);

    List<WithholdingScore> list();
}

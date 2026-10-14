package com.acme.finance.regreport.validation.score;

import java.util.List;
import java.util.Optional;

/** Keeps strict validation scores by code. */
public interface StrictValidationScoreStore {
    Optional<StrictValidationScore> find(String code);

    void save(StrictValidationScore item);

    boolean remove(String code);

    List<StrictValidationScore> list();
}

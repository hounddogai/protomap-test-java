package com.acme.finance.regreport.filing.score;

import java.util.List;
import java.util.Optional;

/** Keeps filing scores by code. */
public interface FilingScoreStore {
    Optional<FilingScore> find(String code);

    void save(FilingScore item);

    boolean remove(String code);

    List<FilingScore> list();
}

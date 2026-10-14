package com.acme.finance.regreport.template.rule;

import java.util.List;
import java.util.Optional;

/** Keeps strict template scores by code. */
public interface StrictTemplateScoreStore {
    Optional<StrictTemplateScore> find(String code);

    void save(StrictTemplateScore item);

    boolean remove(String code);

    List<StrictTemplateScore> list();
}

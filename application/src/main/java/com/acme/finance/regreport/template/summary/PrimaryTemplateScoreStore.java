package com.acme.finance.regreport.template.summary;

import java.util.List;
import java.util.Optional;

/** Keeps primary template scores by code. */
public interface PrimaryTemplateScoreStore {
    Optional<PrimaryTemplateScore> find(String code);

    void save(PrimaryTemplateScore item);

    boolean remove(String code);

    List<PrimaryTemplateScore> list();
}

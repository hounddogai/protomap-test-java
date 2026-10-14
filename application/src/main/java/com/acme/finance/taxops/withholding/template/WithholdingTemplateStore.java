package com.acme.finance.taxops.withholding.template;

import java.util.List;
import java.util.Optional;

/** Keeps withholding templates by code. */
public interface WithholdingTemplateStore {
    Optional<WithholdingTemplate> find(String code);

    void save(WithholdingTemplate item);

    boolean remove(String code);

    List<WithholdingTemplate> list();
}

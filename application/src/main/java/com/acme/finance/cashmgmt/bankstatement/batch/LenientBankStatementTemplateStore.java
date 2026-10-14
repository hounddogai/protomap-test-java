package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.List;
import java.util.Optional;

/** Keeps lenient bank statement templates by code. */
public interface LenientBankStatementTemplateStore {
    Optional<LenientBankStatementTemplate> find(String code);

    void save(LenientBankStatementTemplate item);

    boolean remove(String code);

    List<LenientBankStatementTemplate> list();
}

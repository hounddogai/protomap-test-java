package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement templates by code. */
public interface BankStatementTemplateStore {
    Optional<BankStatementTemplate> find(String code);

    void save(BankStatementTemplate item);

    boolean remove(String code);

    List<BankStatementTemplate> list();
}

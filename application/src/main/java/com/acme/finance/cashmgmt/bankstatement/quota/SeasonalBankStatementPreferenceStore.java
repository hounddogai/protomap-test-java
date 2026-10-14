package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal bank statement preferences by code. */
public interface SeasonalBankStatementPreferenceStore {
    Optional<SeasonalBankStatementPreference> find(String code);

    void save(SeasonalBankStatementPreference item);

    boolean remove(String code);

    List<SeasonalBankStatementPreference> list();
}

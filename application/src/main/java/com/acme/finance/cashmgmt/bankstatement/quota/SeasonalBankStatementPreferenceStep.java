package com.acme.finance.cashmgmt.bankstatement.quota;

/** One step of the seasonal bank statement preference calculation. */
public interface SeasonalBankStatementPreferenceStep {
    String describe();

    double adjust(SeasonalBankStatementPreference item, double value);
}

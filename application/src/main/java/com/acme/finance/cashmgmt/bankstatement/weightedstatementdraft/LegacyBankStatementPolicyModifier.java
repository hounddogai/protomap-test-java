package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

/** One step of the legacy bank statement policy calculation. */
public interface LegacyBankStatementPolicyModifier {
    String describe();

    double adjust(LegacyBankStatementPolicy item, double value);
}

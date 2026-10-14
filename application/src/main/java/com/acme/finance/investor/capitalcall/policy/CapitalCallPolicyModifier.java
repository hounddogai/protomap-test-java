package com.acme.finance.investor.capitalcall.policy;

/** One step of the capital call policy calculation. */
public interface CapitalCallPolicyModifier {
    String describe();

    double adjust(CapitalCallPolicy item, double value);
}

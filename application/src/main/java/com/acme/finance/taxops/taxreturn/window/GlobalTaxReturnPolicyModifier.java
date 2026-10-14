package com.acme.finance.taxops.taxreturn.window;

/** One step of the global tax return policy calculation. */
public interface GlobalTaxReturnPolicyModifier {
    String describe();

    double adjust(GlobalTaxReturnPolicy item, double value);
}

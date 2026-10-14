package com.acme.finance.investor.nav.preference;

/** One step of the regional nav policy calculation. */
public interface RegionalNavPolicyModifier {
    String describe();

    double adjust(RegionalNavPolicy item, double value);
}

package com.acme.finance.spendctl.policybreach.baseline;

/** One step of the policy breach manifest calculation. */
public interface PolicyBreachManifestModifier {
    String describe();

    double adjust(PolicyBreachManifest item, double value);
}

package com.acme.finance.investor.nav.review;

/** One step of the nav manifest calculation. */
public interface NavManifestModifier {
    String describe();

    double adjust(NavManifest item, double value);
}

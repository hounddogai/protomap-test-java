package com.acme.finance.investor.distribution.distributionsnapshot;

/** One step of the lenient distribution manifest calculation. */
public interface LenientDistributionManifestModifier {
    String describe();

    double adjust(LenientDistributionManifest item, double value);
}

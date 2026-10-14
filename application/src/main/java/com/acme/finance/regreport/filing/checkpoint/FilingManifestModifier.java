package com.acme.finance.regreport.filing.checkpoint;

/** One step of the filing manifest calculation. */
public interface FilingManifestModifier {
    String describe();

    double adjust(FilingManifest item, double value);
}

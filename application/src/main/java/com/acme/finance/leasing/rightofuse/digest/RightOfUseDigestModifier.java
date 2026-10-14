package com.acme.finance.leasing.rightofuse.digest;

/** One step of the right of use digest calculation. */
public interface RightOfUseDigestModifier {
    String describe();

    double adjust(RightOfUseDigest item, double value);
}

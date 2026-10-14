package com.acme.finance.taxops.nexus.digest;

/** One step of the nexus digest calculation. */
public interface NexusDigestStep {
    String describe();

    double adjust(NexusDigest item, double value);
}

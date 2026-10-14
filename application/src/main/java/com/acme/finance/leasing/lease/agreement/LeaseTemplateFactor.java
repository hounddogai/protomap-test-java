package com.acme.finance.leasing.lease.agreement;

/** One step of the lease template calculation. */
public interface LeaseTemplateFactor {
    String describe();

    double adjust(LeaseTemplate item, double value);
}

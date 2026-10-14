package com.acme.finance.regreport.attestation.metric;

import java.util.List;

/** A rule a attestation metric must pass. Check returns its problems, or none. */
public interface AttestationMetricRule {
    List<String> check(AttestationMetric item);
}

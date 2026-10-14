package com.acme.finance.regreport.attestation.target;

import java.util.List;

/** A rule a attestation forecast must pass. Check returns its problems, or none. */
public interface AttestationForecastRule {
    List<String> check(AttestationForecast item);
}

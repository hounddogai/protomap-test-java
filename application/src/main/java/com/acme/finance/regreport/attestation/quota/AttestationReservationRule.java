package com.acme.finance.regreport.attestation.quota;

import java.util.List;

/** A rule a attestation reservation must pass. Check returns its problems, or none. */
public interface AttestationReservationRule {
    List<String> check(AttestationReservation item);
}

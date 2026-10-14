package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.List;

/** A rule a seasonal attestation reservation must pass. Check returns its problems, or none. */
public interface SeasonalAttestationReservationRule {
    List<String> check(SeasonalAttestationReservation item);
}

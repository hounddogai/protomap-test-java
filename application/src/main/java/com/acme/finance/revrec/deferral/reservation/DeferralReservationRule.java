package com.acme.finance.revrec.deferral.reservation;

import java.util.List;

/** A rule a deferral reservation must pass. Check returns its problems, or none. */
public interface DeferralReservationRule {
    List<String> check(DeferralReservation item);
}

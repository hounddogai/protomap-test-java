package com.acme.finance.investor.commitment.reservation;

import java.util.List;

/** A rule a commitment reservation must pass. Check returns its problems, or none. */
public interface CommitmentReservationRule {
    List<String> check(CommitmentReservation item);
}

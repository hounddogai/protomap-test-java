package com.acme.finance.closeops.journal.reservation;

import java.util.List;

/** A rule a journal reservation must pass. Check returns its problems, or none. */
public interface JournalReservationRule {
    List<String> check(JournalReservation item);
}

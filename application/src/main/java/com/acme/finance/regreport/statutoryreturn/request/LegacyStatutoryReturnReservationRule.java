package com.acme.finance.regreport.statutoryreturn.request;

import java.util.List;

/** A rule a legacy statutory return reservation must pass. Check returns its problems, or none. */
public interface LegacyStatutoryReturnReservationRule {
    List<String> check(LegacyStatutoryReturnReservation item);
}

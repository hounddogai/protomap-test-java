package com.acme.finance.revrec.contract.assignment;

import java.util.List;

/** A rule a adaptive contract reservation must pass. Check returns its problems, or none. */
public interface AdaptiveContractReservationRule {
    List<String> check(AdaptiveContractReservation item);
}

package com.acme.finance.revrec.contract.score;

import java.util.List;

/** A rule a lenient contract reservation must pass. Check returns its problems, or none. */
public interface LenientContractReservationRule {
    List<String> check(LenientContractReservation item);
}

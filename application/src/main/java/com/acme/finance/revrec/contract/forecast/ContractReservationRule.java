package com.acme.finance.revrec.contract.forecast;

import java.util.List;

/** A rule a contract reservation must pass. Check returns its problems, or none. */
public interface ContractReservationRule {
    List<String> check(ContractReservation item);
}

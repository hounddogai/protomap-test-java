package com.acme.finance.investor.allocation.assignment;

import java.util.List;

/** A rule a allocation reservation must pass. Check returns its problems, or none. */
public interface AllocationReservationRule {
    List<String> check(AllocationReservation item);
}

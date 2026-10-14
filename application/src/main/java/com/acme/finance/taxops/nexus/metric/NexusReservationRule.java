package com.acme.finance.taxops.nexus.metric;

import java.util.List;

/** A rule a nexus reservation must pass. Check returns its problems, or none. */
public interface NexusReservationRule {
    List<String> check(NexusReservation item);
}

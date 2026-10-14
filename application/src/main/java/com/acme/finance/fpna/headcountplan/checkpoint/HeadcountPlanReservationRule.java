package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.List;

/** A rule a headcount plan reservation must pass. Check returns its problems, or none. */
public interface HeadcountPlanReservationRule {
    List<String> check(HeadcountPlanReservation item);
}

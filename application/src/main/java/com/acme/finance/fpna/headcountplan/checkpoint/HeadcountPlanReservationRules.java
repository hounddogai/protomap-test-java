package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanReservationRules {
    private HeadcountPlanReservationRules() {}

    public static HeadcountPlanReservationValidator defaultHeadcountPlanReservationValidator() {
        return new HeadcountPlanReservationValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanReservationCountryLengthRule(64),
                        new HeadcountPlanReservationLabelLengthRule(1000),
                        new HeadcountPlanReservationAllowedLabelRule(new ArrayList<>()))));
    }
}

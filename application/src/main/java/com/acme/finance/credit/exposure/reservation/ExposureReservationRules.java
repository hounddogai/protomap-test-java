package com.acme.finance.credit.exposure.reservation;

import java.util.ArrayList;
import java.util.List;

public final class ExposureReservationRules {
    private ExposureReservationRules() {}

    public static ExposureReservationValidator defaultExposureReservationValidator() {
        return new ExposureReservationValidator(
                new ArrayList<>(List.of(
                        new ExposureReservationNameLengthRule(32),
                        new ExposureReservationCodePrefixRule("Q"),
                        new ExposureReservationSegmentLengthRule(86400),
                        new ExposureReservationCostCenterLengthRule(32),
                        new ExposureReservationCodeLengthRule(3600))));
    }
}

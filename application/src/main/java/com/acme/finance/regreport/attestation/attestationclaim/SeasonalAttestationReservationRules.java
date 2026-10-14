package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalAttestationReservationRules {
    private SeasonalAttestationReservationRules() {}

    public static SeasonalAttestationReservationValidator defaultSeasonalAttestationReservationValidator() {
        return new SeasonalAttestationReservationValidator(
                new ArrayList<>(List.of(
                        new SeasonalAttestationReservationMinimumRangeRule(8.5, 3654.4),
                        new SeasonalAttestationReservationFloorValueRangeRule(4.3, 391.1),
                        new SeasonalAttestationReservationRequiredNameRule("seasonal attestation reservation needs an entry"),
                        new SeasonalAttestationReservationRequiredCodeRule("seasonal attestation reservation needs an entry"),
                        new SeasonalAttestationReservationDurationMinutesRangeRule(255, 1000),
                        new SeasonalAttestationReservationRequiredGlAccountRule(
                                "seasonal attestation reservation needs an entry"))));
    }
}

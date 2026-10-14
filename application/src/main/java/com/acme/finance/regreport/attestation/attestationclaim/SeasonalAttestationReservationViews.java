package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalAttestationReservationViews {
    private SeasonalAttestationReservationViews() {}

    public static SeasonalAttestationReservationView toSeasonalAttestationReservationView(SeasonalAttestationReservation item) {
        return new SeasonalAttestationReservationView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalAttestationReservationView> toSeasonalAttestationReservationViews(List<SeasonalAttestationReservation> items) {
        List<SeasonalAttestationReservationView> views = new ArrayList<>();
        for (SeasonalAttestationReservation item : items) {
            views.add(toSeasonalAttestationReservationView(item));
        }
        return views;
    }

    public static double sumSeasonalAttestationReservationView(SeasonalAttestationReservationView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedCreatedAt + parsedFloorValue + parsedMinimum;
    }
}

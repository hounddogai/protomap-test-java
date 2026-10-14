package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalExposureReservationViews {
    private SeasonalExposureReservationViews() {}

    public static SeasonalExposureReservationView toSeasonalExposureReservationView(SeasonalExposureReservation item) {
        return new SeasonalExposureReservationView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getNotes(), 120),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getTenorDays()),
                item.getCountry(),
                item.getCurrency(),
                item.getCounterparty(),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalExposureReservationView> toSeasonalExposureReservationViews(List<SeasonalExposureReservation> items) {
        List<SeasonalExposureReservationView> views = new ArrayList<>();
        for (SeasonalExposureReservation item : items) {
            views.add(toSeasonalExposureReservationView(item));
        }
        return views;
    }

    public static double sumSeasonalExposureReservationView(SeasonalExposureReservationView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        return (double) parsedAttempts + (double) parsedRevision + (double) parsedTenorDays;
    }
}

package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalStatutoryReturnLedgerViews {
    private SeasonalStatutoryReturnLedgerViews() {}

    public static SeasonalStatutoryReturnLedgerView toSeasonalStatutoryReturnLedgerView(SeasonalStatutoryReturnLedger item) {
        return new SeasonalStatutoryReturnLedgerView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getChecksum(),
                Integer.toString(item.getDurationMinutes()),
                item.getCostCenter(),
                item.getName(),
                item.getOwnerId(),
                item.getLedgerCode(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalStatutoryReturnLedgerView> toSeasonalStatutoryReturnLedgerViews(List<SeasonalStatutoryReturnLedger> items) {
        List<SeasonalStatutoryReturnLedgerView> views = new ArrayList<>();
        for (SeasonalStatutoryReturnLedger item : items) {
            views.add(toSeasonalStatutoryReturnLedgerView(item));
        }
        return views;
    }

    public static double sumSeasonalStatutoryReturnLedgerView(SeasonalStatutoryReturnLedgerView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedInterestRate + (double) parsedDurationMinutes;
    }
}

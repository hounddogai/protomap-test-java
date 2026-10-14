package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundReservationViews {
    private FundReservationViews() {}

    public static FundReservationView toFundReservationView(FundReservation item) {
        return new FundReservationView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                item.getCurrency(),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getExpiresAt()),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundReservationView> toFundReservationViews(List<FundReservation> items) {
        List<FundReservationView> views = new ArrayList<>();
        for (FundReservation item : items) {
            views.add(toFundReservationView(item));
        }
        return views;
    }

    public static double sumFundReservationView(FundReservationView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedMargin + parsedThreshold + (double) parsedExpiresAt;
    }
}

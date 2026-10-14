package com.acme.finance.credit.creditline.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryCreditLineWindowViews {
    private PrimaryCreditLineWindowViews() {}

    public static PrimaryCreditLineWindowView toPrimaryCreditLineWindowView(PrimaryCreditLineWindow item) {
        return new PrimaryCreditLineWindowView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                item.getChecksum(),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryCreditLineWindowView> toPrimaryCreditLineWindowViews(List<PrimaryCreditLineWindow> items) {
        List<PrimaryCreditLineWindowView> views = new ArrayList<>();
        for (PrimaryCreditLineWindow item : items) {
            views.add(toPrimaryCreditLineWindowView(item));
        }
        return views;
    }

    public static double sumPrimaryCreditLineWindowView(PrimaryCreditLineWindowView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedExpiresAt + parsedInterestRate;
    }
}

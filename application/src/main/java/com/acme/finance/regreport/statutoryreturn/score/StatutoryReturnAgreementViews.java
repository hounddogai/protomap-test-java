package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnAgreementViews {
    private StatutoryReturnAgreementViews() {}

    public static StatutoryReturnAgreementView toStatutoryReturnAgreementView(StatutoryReturnAgreement item) {
        return new StatutoryReturnAgreementView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getAttempts()),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnAgreementView> toStatutoryReturnAgreementViews(List<StatutoryReturnAgreement> items) {
        List<StatutoryReturnAgreementView> views = new ArrayList<>();
        for (StatutoryReturnAgreement item : items) {
            views.add(toStatutoryReturnAgreementView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnAgreementView(StatutoryReturnAgreementView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedWeight + parsedDiscount + (double) parsedAttempts;
    }
}

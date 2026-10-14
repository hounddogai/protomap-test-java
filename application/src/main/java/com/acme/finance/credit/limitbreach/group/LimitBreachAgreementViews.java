package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachAgreementViews {
    private LimitBreachAgreementViews() {}

    public static LimitBreachAgreementView toLimitBreachAgreementView(LimitBreachAgreement item) {
        return new LimitBreachAgreementView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getGlAccount(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getCountry(), 80),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachAgreementView> toLimitBreachAgreementViews(List<LimitBreachAgreement> items) {
        List<LimitBreachAgreementView> views = new ArrayList<>();
        for (LimitBreachAgreement item : items) {
            views.add(toLimitBreachAgreementView(item));
        }
        return views;
    }

    public static double sumLimitBreachAgreementView(LimitBreachAgreementView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedExposure + parsedInterestRate + (double) parsedDurationMinutes;
    }
}

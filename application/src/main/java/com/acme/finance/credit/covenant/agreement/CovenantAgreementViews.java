package com.acme.finance.credit.covenant.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantAgreementViews {
    private CovenantAgreementViews() {}

    public static CovenantAgreementView toCovenantAgreementView(CovenantAgreement item) {
        return new CovenantAgreementView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getExternalRef(), 80),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantAgreementView> toCovenantAgreementViews(List<CovenantAgreement> items) {
        List<CovenantAgreementView> views = new ArrayList<>();
        for (CovenantAgreement item : items) {
            views.add(toCovenantAgreementView(item));
        }
        return views;
    }

    public static double sumCovenantAgreementView(CovenantAgreementView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedValueDate + parsedBudget + (double) parsedWindowDays;
    }
}

package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientStatutoryReturnAgreementViews {
    private LenientStatutoryReturnAgreementViews() {}

    public static LenientStatutoryReturnAgreementView toLenientStatutoryReturnAgreementView(LenientStatutoryReturnAgreement item) {
        return new LenientStatutoryReturnAgreementView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getQuantity()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientStatutoryReturnAgreementView> toLenientStatutoryReturnAgreementViews(List<LenientStatutoryReturnAgreement> items) {
        List<LenientStatutoryReturnAgreementView> views = new ArrayList<>();
        for (LenientStatutoryReturnAgreement item : items) {
            views.add(toLenientStatutoryReturnAgreementView(item));
        }
        return views;
    }

    public static double sumLenientStatutoryReturnAgreementView(LenientStatutoryReturnAgreementView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return (double) parsedQuantity + parsedBudget;
    }
}

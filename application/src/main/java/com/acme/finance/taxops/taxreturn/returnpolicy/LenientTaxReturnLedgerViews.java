package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientTaxReturnLedgerViews {
    private LenientTaxReturnLedgerViews() {}

    public static LenientTaxReturnLedgerView toLenientTaxReturnLedgerView(LenientTaxReturnLedger item) {
        return new LenientTaxReturnLedgerView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getReviewer(),
                item.getOwnerId(),
                item.getExternalRef(),
                String.valueOf(item.isPinned()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientTaxReturnLedgerView> toLenientTaxReturnLedgerViews(List<LenientTaxReturnLedger> items) {
        List<LenientTaxReturnLedgerView> views = new ArrayList<>();
        for (LenientTaxReturnLedger item : items) {
            views.add(toLenientTaxReturnLedgerView(item));
        }
        return views;
    }

    public static double sumLenientTaxReturnLedgerView(LenientTaxReturnLedgerView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedTenorDays + parsedApprovalLimit;
    }
}

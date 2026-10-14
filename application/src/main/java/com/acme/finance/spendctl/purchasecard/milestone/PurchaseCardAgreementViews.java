package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardAgreementViews {
    private PurchaseCardAgreementViews() {}

    public static PurchaseCardAgreementView toPurchaseCardAgreementView(PurchaseCardAgreement item) {
        return new PurchaseCardAgreementView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getEntityCode(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getBatchSize()),
                item.getInvoiceRef(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardAgreementView> toPurchaseCardAgreementViews(List<PurchaseCardAgreement> items) {
        List<PurchaseCardAgreementView> views = new ArrayList<>();
        for (PurchaseCardAgreement item : items) {
            views.add(toPurchaseCardAgreementView(item));
        }
        return views;
    }

    public static double sumPurchaseCardAgreementView(PurchaseCardAgreementView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return parsedMargin + (double) parsedUpdatedAt + (double) parsedBatchSize;
    }
}

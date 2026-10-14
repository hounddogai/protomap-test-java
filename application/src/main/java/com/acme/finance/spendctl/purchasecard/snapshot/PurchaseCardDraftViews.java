package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardDraftViews {
    private PurchaseCardDraftViews() {}

    public static PurchaseCardDraftView toPurchaseCardDraftView(PurchaseCardDraft item) {
        return new PurchaseCardDraftView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getChannel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardDraftView> toPurchaseCardDraftViews(List<PurchaseCardDraft> items) {
        List<PurchaseCardDraftView> views = new ArrayList<>();
        for (PurchaseCardDraft item : items) {
            views.add(toPurchaseCardDraftView(item));
        }
        return views;
    }

    public static double sumPurchaseCardDraftView(PurchaseCardDraftView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedAttempts + parsedWeight + (double) parsedValueDate;
    }
}

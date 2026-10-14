package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardLedgerViews {
    private PurchaseCardLedgerViews() {}

    public static PurchaseCardLedgerView toPurchaseCardLedgerView(PurchaseCardLedger item) {
        return new PurchaseCardLedgerView(
                item.getCode(),
                item.getName(),
                item.getSource(),
                Text.truncate(item.getContactEmail(), 120),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardLedgerView> toPurchaseCardLedgerViews(List<PurchaseCardLedger> items) {
        List<PurchaseCardLedgerView> views = new ArrayList<>();
        for (PurchaseCardLedger item : items) {
            views.add(toPurchaseCardLedgerView(item));
        }
        return views;
    }

    public static double sumPurchaseCardLedgerView(PurchaseCardLedgerView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedScore;
    }
}

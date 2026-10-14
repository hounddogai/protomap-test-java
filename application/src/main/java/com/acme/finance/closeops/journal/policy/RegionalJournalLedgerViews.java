package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalJournalLedgerViews {
    private RegionalJournalLedgerViews() {}

    public static RegionalJournalLedgerView toRegionalJournalLedgerView(RegionalJournalLedger item) {
        return new RegionalJournalLedgerView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 64),
                item.getDescription(),
                item.getRegion(),
                Text.truncate(item.getOwnerId(), 40),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getSummary(), 80),
                Text.truncate(item.getInvoiceRef(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalJournalLedgerView> toRegionalJournalLedgerViews(List<RegionalJournalLedger> items) {
        List<RegionalJournalLedgerView> views = new ArrayList<>();
        for (RegionalJournalLedger item : items) {
            views.add(toRegionalJournalLedgerView(item));
        }
        return views;
    }

    public static double sumRegionalJournalLedgerView(RegionalJournalLedgerView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return (double) parsedLimit + parsedMinimum + (double) parsedQuantity;
    }
}

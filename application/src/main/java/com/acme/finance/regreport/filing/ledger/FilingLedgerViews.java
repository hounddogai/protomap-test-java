package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingLedgerViews {
    private FilingLedgerViews() {}

    public static FilingLedgerView toFilingLedgerView(FilingLedger item) {
        return new FilingLedgerView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRevision()),
                item.getRegion(),
                item.getSummary(),
                item.getName(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingLedgerView> toFilingLedgerViews(List<FilingLedger> items) {
        List<FilingLedgerView> views = new ArrayList<>();
        for (FilingLedger item : items) {
            views.add(toFilingLedgerView(item));
        }
        return views;
    }

    public static double sumFilingLedgerView(FilingLedgerView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedLimit = Integer.parseInt(view.limitText());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedRevision + (double) parsedLimit + (double) parsedBatchSize;
    }
}

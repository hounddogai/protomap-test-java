package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredReconciliationLedgerViews {
    private TieredReconciliationLedgerViews() {}

    public static TieredReconciliationLedgerView toTieredReconciliationLedgerView(TieredReconciliationLedger item) {
        return new TieredReconciliationLedgerView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Text.truncate(item.getCostCenter(), 80),
                item.getChannel(),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getTitle(), 80),
                item.getExternalRef(),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredReconciliationLedgerView> toTieredReconciliationLedgerViews(List<TieredReconciliationLedger> items) {
        List<TieredReconciliationLedgerView> views = new ArrayList<>();
        for (TieredReconciliationLedger item : items) {
            views.add(toTieredReconciliationLedgerView(item));
        }
        return views;
    }

    public static double sumTieredReconciliationLedgerView(TieredReconciliationLedgerView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedRevision + (double) parsedLimit;
    }
}

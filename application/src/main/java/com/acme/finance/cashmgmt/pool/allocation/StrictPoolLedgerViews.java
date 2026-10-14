package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictPoolLedgerViews {
    private StrictPoolLedgerViews() {}

    public static StrictPoolLedgerView toStrictPoolLedgerView(StrictPoolLedger item) {
        return new StrictPoolLedgerView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getDescription(), 80),
                item.getSource(),
                item.getUnit(),
                item.getCostCenter(),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictPoolLedgerView> toStrictPoolLedgerViews(List<StrictPoolLedger> items) {
        List<StrictPoolLedgerView> views = new ArrayList<>();
        for (StrictPoolLedger item : items) {
            views.add(toStrictPoolLedgerView(item));
        }
        return views;
    }

    public static double sumStrictPoolLedgerView(StrictPoolLedgerView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedQuantity;
    }
}

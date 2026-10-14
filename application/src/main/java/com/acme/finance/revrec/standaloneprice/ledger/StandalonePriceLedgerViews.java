package com.acme.finance.revrec.standaloneprice.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceLedgerViews {
    private StandalonePriceLedgerViews() {}

    public static StandalonePriceLedgerView toStandalonePriceLedgerView(StandalonePriceLedger item) {
        return new StandalonePriceLedgerView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getExternalRef(), 80),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceLedgerView> toStandalonePriceLedgerViews(List<StandalonePriceLedger> items) {
        List<StandalonePriceLedgerView> views = new ArrayList<>();
        for (StandalonePriceLedger item : items) {
            views.add(toStandalonePriceLedgerView(item));
        }
        return views;
    }

    public static double sumStandalonePriceLedgerView(StandalonePriceLedgerView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedCapacity + parsedDiscount;
    }
}

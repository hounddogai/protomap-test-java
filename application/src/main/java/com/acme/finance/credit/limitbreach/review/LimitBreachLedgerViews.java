package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachLedgerViews {
    private LimitBreachLedgerViews() {}

    public static LimitBreachLedgerView toLimitBreachLedgerView(LimitBreachLedger item) {
        return new LimitBreachLedgerView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getTimezone(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.isActive()),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getEntityCode(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachLedgerView> toLimitBreachLedgerViews(List<LimitBreachLedger> items) {
        List<LimitBreachLedgerView> views = new ArrayList<>();
        for (LimitBreachLedger item : items) {
            views.add(toLimitBreachLedgerView(item));
        }
        return views;
    }

    public static double sumLimitBreachLedgerView(LimitBreachLedgerView view) {
        double parsedRate = Double.parseDouble(view.rate());
        return parsedRate;
    }
}

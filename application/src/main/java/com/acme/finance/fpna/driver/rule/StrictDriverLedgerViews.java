package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictDriverLedgerViews {
    private StrictDriverLedgerViews() {}

    public static StrictDriverLedgerView toStrictDriverLedgerView(StrictDriverLedger item) {
        return new StrictDriverLedgerView(
                item.getCode(),
                item.getTitle(),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getChannel(),
                Text.truncate(item.getCostCenter(), 64),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictDriverLedgerView> toStrictDriverLedgerViews(List<StrictDriverLedger> items) {
        List<StrictDriverLedgerView> views = new ArrayList<>();
        for (StrictDriverLedger item : items) {
            views.add(toStrictDriverLedgerView(item));
        }
        return views;
    }

    public static double sumStrictDriverLedgerView(StrictDriverLedgerView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedCost + parsedExposure;
    }
}

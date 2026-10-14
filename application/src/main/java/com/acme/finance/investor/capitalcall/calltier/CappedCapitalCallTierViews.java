package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedCapitalCallTierViews {
    private CappedCapitalCallTierViews() {}

    public static CappedCapitalCallTierView toCappedCapitalCallTierView(CappedCapitalCallTier item) {
        return new CappedCapitalCallTierView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getBatchSize()),
                item.getCountry(),
                Text.truncate(item.getTimezone(), 40),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getExternalRef(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedCapitalCallTierView> toCappedCapitalCallTierViews(List<CappedCapitalCallTier> items) {
        List<CappedCapitalCallTierView> views = new ArrayList<>();
        for (CappedCapitalCallTier item : items) {
            views.add(toCappedCapitalCallTierView(item));
        }
        return views;
    }

    public static double sumCappedCapitalCallTierView(CappedCapitalCallTierView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedExpiresAt + (double) parsedBatchSize + parsedDiscount;
    }
}

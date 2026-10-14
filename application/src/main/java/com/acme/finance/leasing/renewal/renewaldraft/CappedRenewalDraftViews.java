package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedRenewalDraftViews {
    private CappedRenewalDraftViews() {}

    public static CappedRenewalDraftView toCappedRenewalDraftView(CappedRenewalDraft item) {
        return new CappedRenewalDraftView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 80),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedRenewalDraftView> toCappedRenewalDraftViews(List<CappedRenewalDraft> items) {
        List<CappedRenewalDraftView> views = new ArrayList<>();
        for (CappedRenewalDraft item : items) {
            views.add(toCappedRenewalDraftView(item));
        }
        return views;
    }

    public static double sumCappedRenewalDraftView(CappedRenewalDraftView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        double parsedMargin = Double.parseDouble(view.marginText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedMinimum + parsedMargin + (double) parsedUpdatedAt;
    }
}

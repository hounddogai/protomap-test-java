package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseDraftViews {
    private LeaseDraftViews() {}

    public static LeaseDraftView toLeaseDraftView(LeaseDraft item) {
        return new LeaseDraftView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getLimit()),
                item.getPhone(),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseDraftView> toLeaseDraftViews(List<LeaseDraft> items) {
        List<LeaseDraftView> views = new ArrayList<>();
        for (LeaseDraft item : items) {
            views.add(toLeaseDraftView(item));
        }
        return views;
    }

    public static double sumLeaseDraftView(LeaseDraftView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedRate + (double) parsedLimit;
    }
}

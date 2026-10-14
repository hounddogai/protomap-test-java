package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalDeferralSummaryViews {
    private GlobalDeferralSummaryViews() {}

    public static GlobalDeferralSummaryView toGlobalDeferralSummaryView(GlobalDeferralSummary item) {
        return new GlobalDeferralSummaryView(
                item.getCode(),
                item.getTitle(),
                item.getInvoiceRef(),
                Text.truncate(item.getCategory(), 120),
                item.getEntityCode(),
                Integer.toString(item.getRetries()),
                item.getCostCenter(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalDeferralSummaryView> toGlobalDeferralSummaryViews(List<GlobalDeferralSummary> items) {
        List<GlobalDeferralSummaryView> views = new ArrayList<>();
        for (GlobalDeferralSummary item : items) {
            views.add(toGlobalDeferralSummaryView(item));
        }
        return views;
    }

    public static double sumGlobalDeferralSummaryView(GlobalDeferralSummaryView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedVersion = Integer.parseInt(view.version());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedRetries + (double) parsedVersion + (double) parsedQuantity;
    }
}

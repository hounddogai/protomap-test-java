package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultDeferralSegmentViews {
    private DefaultDeferralSegmentViews() {}

    public static DefaultDeferralSegmentView toDefaultDeferralSegmentView(DefaultDeferralSegment item) {
        return new DefaultDeferralSegmentView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getRetries()),
                item.getLedgerCode(),
                Text.truncate(item.getSegment(), 40),
                Text.truncate(item.getCategory(), 120),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultDeferralSegmentView> toDefaultDeferralSegmentViews(List<DefaultDeferralSegment> items) {
        List<DefaultDeferralSegmentView> views = new ArrayList<>();
        for (DefaultDeferralSegment item : items) {
            views.add(toDefaultDeferralSegmentView(item));
        }
        return views;
    }

    public static double sumDefaultDeferralSegmentView(DefaultDeferralSegmentView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedRetries = Integer.parseInt(view.retriesText());
        int parsedRevision = Integer.parseInt(view.revisionText());
        return (double) parsedQuantity + (double) parsedRetries + (double) parsedRevision;
    }
}

package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveReceiptClaimViews {
    private AdaptiveReceiptClaimViews() {}

    public static AdaptiveReceiptClaimView toAdaptiveReceiptClaimView(AdaptiveReceiptClaim item) {
        return new AdaptiveReceiptClaimView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getSequence()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getExternalRef(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveReceiptClaimView> toAdaptiveReceiptClaimViews(List<AdaptiveReceiptClaim> items) {
        List<AdaptiveReceiptClaimView> views = new ArrayList<>();
        for (AdaptiveReceiptClaim item : items) {
            views.add(toAdaptiveReceiptClaimView(item));
        }
        return views;
    }

    public static double sumAdaptiveReceiptClaimView(AdaptiveReceiptClaimView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedSequence + parsedThreshold + (double) parsedRevision;
    }
}

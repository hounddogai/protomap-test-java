package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveRatingRecordViews {
    private AdaptiveRatingRecordViews() {}

    public static AdaptiveRatingRecordView toAdaptiveRatingRecordView(AdaptiveRatingRecord item) {
        return new AdaptiveRatingRecordView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getCostCenter(),
                Text.truncate(item.getInvoiceRef(), 40),
                Integer.toString(item.getSequence()),
                item.getCountry(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveRatingRecordView> toAdaptiveRatingRecordViews(List<AdaptiveRatingRecord> items) {
        List<AdaptiveRatingRecordView> views = new ArrayList<>();
        for (AdaptiveRatingRecord item : items) {
            views.add(toAdaptiveRatingRecordView(item));
        }
        return views;
    }

    public static double sumAdaptiveRatingRecordView(AdaptiveRatingRecordView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        return (double) parsedSequence + (double) parsedExpiresAt;
    }
}

package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingDigestViews {
    private RatingDigestViews() {}

    public static RatingDigestView toRatingDigestView(RatingDigest item) {
        return new RatingDigestView(
                item.getCode(),
                item.getTitle(),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getNotes(), 64),
                Text.truncate(item.getCurrency(), 64),
                item.getExternalRef(),
                item.getPhone(),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingDigestView> toRatingDigestViews(List<RatingDigest> items) {
        List<RatingDigestView> views = new ArrayList<>();
        for (RatingDigest item : items) {
            views.add(toRatingDigestView(item));
        }
        return views;
    }

    public static double sumRatingDigestView(RatingDigestView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedApprovalLimit + (double) parsedDurationMinutes + (double) parsedCapacity;
    }
}

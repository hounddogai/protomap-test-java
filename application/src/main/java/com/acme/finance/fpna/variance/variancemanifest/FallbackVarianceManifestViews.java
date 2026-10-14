package com.acme.finance.fpna.variance.variancemanifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackVarianceManifestViews {
    private FallbackVarianceManifestViews() {}

    public static FallbackVarianceManifestView toFallbackVarianceManifestView(FallbackVarianceManifest item) {
        return new FallbackVarianceManifestView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getRetries()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackVarianceManifestView> toFallbackVarianceManifestViews(List<FallbackVarianceManifest> items) {
        List<FallbackVarianceManifestView> views = new ArrayList<>();
        for (FallbackVarianceManifest item : items) {
            views.add(toFallbackVarianceManifestView(item));
        }
        return views;
    }

    public static double sumFallbackVarianceManifestView(FallbackVarianceManifestView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedBookingDate + parsedInterestRate + (double) parsedUpdatedAt;
    }
}

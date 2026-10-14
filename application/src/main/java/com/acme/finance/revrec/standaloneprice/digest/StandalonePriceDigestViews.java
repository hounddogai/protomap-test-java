package com.acme.finance.revrec.standaloneprice.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceDigestViews {
    private StandalonePriceDigestViews() {}

    public static StandalonePriceDigestView toStandalonePriceDigestView(StandalonePriceDigest item) {
        return new StandalonePriceDigestView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceDigestView> toStandalonePriceDigestViews(List<StandalonePriceDigest> items) {
        List<StandalonePriceDigestView> views = new ArrayList<>();
        for (StandalonePriceDigest item : items) {
            views.add(toStandalonePriceDigestView(item));
        }
        return views;
    }

    public static double sumStandalonePriceDigestView(StandalonePriceDigestView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedBookingDate + (double) parsedEndsAt + (double) parsedVersion;
    }
}

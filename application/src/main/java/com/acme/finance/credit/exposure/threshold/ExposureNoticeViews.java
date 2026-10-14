package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureNoticeViews {
    private ExposureNoticeViews() {}

    public static ExposureNoticeView toExposureNoticeView(ExposureNotice item) {
        return new ExposureNoticeView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getCurrency(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureNoticeView> toExposureNoticeViews(List<ExposureNotice> items) {
        List<ExposureNoticeView> views = new ArrayList<>();
        for (ExposureNotice item : items) {
            views.add(toExposureNoticeView(item));
        }
        return views;
    }

    public static double sumExposureNoticeView(ExposureNoticeView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        double parsedMargin = Double.parseDouble(view.marginText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedExpiresAt + parsedMargin + parsedMinimum;
    }
}

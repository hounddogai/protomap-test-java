package com.acme.finance.fpna.variance.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceNoticeViews {
    private VarianceNoticeViews() {}

    public static VarianceNoticeView toVarianceNoticeView(VarianceNotice item) {
        return new VarianceNoticeView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getEntityCode(), 80),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceNoticeView> toVarianceNoticeViews(List<VarianceNotice> items) {
        List<VarianceNoticeView> views = new ArrayList<>();
        for (VarianceNotice item : items) {
            views.add(toVarianceNoticeView(item));
        }
        return views;
    }

    public static double sumVarianceNoticeView(VarianceNoticeView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedExposure + (double) parsedRevision + parsedMargin;
    }
}

package com.acme.finance.credit.exposure.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureTemplateViews {
    private ExposureTemplateViews() {}

    public static ExposureTemplateView toExposureTemplateView(ExposureTemplate item) {
        return new ExposureTemplateView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureTemplateView> toExposureTemplateViews(List<ExposureTemplate> items) {
        List<ExposureTemplateView> views = new ArrayList<>();
        for (ExposureTemplate item : items) {
            views.add(toExposureTemplateView(item));
        }
        return views;
    }

    public static double sumExposureTemplateView(ExposureTemplateView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedRate + parsedPrincipal + (double) parsedRevision;
    }
}

package com.acme.finance.credit.exposure.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureSummaryViews {
    private ExposureSummaryViews() {}

    public static ExposureSummaryView toExposureSummaryView(ExposureSummary item) {
        return new ExposureSummaryView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getCreatedAt()),
                item.getContactEmail(),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureSummaryView> toExposureSummaryViews(List<ExposureSummary> items) {
        List<ExposureSummaryView> views = new ArrayList<>();
        for (ExposureSummary item : items) {
            views.add(toExposureSummaryView(item));
        }
        return views;
    }

    public static double sumExposureSummaryView(ExposureSummaryView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedCreatedAt;
    }
}

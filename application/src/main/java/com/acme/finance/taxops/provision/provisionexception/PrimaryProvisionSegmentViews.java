package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryProvisionSegmentViews {
    private PrimaryProvisionSegmentViews() {}

    public static PrimaryProvisionSegmentView toPrimaryProvisionSegmentView(PrimaryProvisionSegment item) {
        return new PrimaryProvisionSegmentView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getLocale(), 120),
                Text.truncate(item.getRegion(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryProvisionSegmentView> toPrimaryProvisionSegmentViews(List<PrimaryProvisionSegment> items) {
        List<PrimaryProvisionSegmentView> views = new ArrayList<>();
        for (PrimaryProvisionSegment item : items) {
            views.add(toPrimaryProvisionSegmentView(item));
        }
        return views;
    }

    public static double sumPrimaryProvisionSegmentView(PrimaryProvisionSegmentView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        return (double) parsedCreatedAt;
    }
}

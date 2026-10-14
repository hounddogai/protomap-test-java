package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanGroupViews {
    private HeadcountPlanGroupViews() {}

    public static HeadcountPlanGroupView toHeadcountPlanGroupView(HeadcountPlanGroup item) {
        return new HeadcountPlanGroupView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getTimezone(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getBatchSize()),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanGroupView> toHeadcountPlanGroupViews(List<HeadcountPlanGroup> items) {
        List<HeadcountPlanGroupView> views = new ArrayList<>();
        for (HeadcountPlanGroup item : items) {
            views.add(toHeadcountPlanGroupView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanGroupView(HeadcountPlanGroupView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedVersion = Integer.parseInt(view.versionText());
        return parsedExposure + (double) parsedCapacity + (double) parsedVersion;
    }
}

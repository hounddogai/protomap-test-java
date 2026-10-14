package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanBundleViews {
    private HeadcountPlanBundleViews() {}

    public static HeadcountPlanBundleView toHeadcountPlanBundleView(HeadcountPlanBundle item) {
        return new HeadcountPlanBundleView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getCapacity()),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getContactEmail(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanBundleView> toHeadcountPlanBundleViews(List<HeadcountPlanBundle> items) {
        List<HeadcountPlanBundleView> views = new ArrayList<>();
        for (HeadcountPlanBundle item : items) {
            views.add(toHeadcountPlanBundleView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanBundleView(HeadcountPlanBundleView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedExposure = Double.parseDouble(view.exposureText());
        return (double) parsedCapacity + parsedRatio + parsedExposure;
    }
}

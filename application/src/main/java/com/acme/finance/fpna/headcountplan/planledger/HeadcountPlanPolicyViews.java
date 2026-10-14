package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanPolicyViews {
    private HeadcountPlanPolicyViews() {}

    public static HeadcountPlanPolicyView toHeadcountPlanPolicyView(HeadcountPlanPolicy item) {
        return new HeadcountPlanPolicyView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanPolicyView> toHeadcountPlanPolicyViews(List<HeadcountPlanPolicy> items) {
        List<HeadcountPlanPolicyView> views = new ArrayList<>();
        for (HeadcountPlanPolicy item : items) {
            views.add(toHeadcountPlanPolicyView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanPolicyView(HeadcountPlanPolicyView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedExposure + parsedWeight + parsedFloorValue;
    }
}

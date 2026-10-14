package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingHeadcountPlanPolicyViews {
    private PendingHeadcountPlanPolicyViews() {}

    public static PendingHeadcountPlanPolicyView toPendingHeadcountPlanPolicyView(PendingHeadcountPlanPolicy item) {
        return new PendingHeadcountPlanPolicyView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 80),
                item.getTimezone(),
                Text.truncate(item.getCategory(), 120),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingHeadcountPlanPolicyView> toPendingHeadcountPlanPolicyViews(List<PendingHeadcountPlanPolicy> items) {
        List<PendingHeadcountPlanPolicyView> views = new ArrayList<>();
        for (PendingHeadcountPlanPolicy item : items) {
            views.add(toPendingHeadcountPlanPolicyView(item));
        }
        return views;
    }

    public static double sumPendingHeadcountPlanPolicyView(PendingHeadcountPlanPolicyView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedThreshold;
    }
}

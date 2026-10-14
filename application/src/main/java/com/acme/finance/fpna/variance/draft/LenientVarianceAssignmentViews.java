package com.acme.finance.fpna.variance.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientVarianceAssignmentViews {
    private LenientVarianceAssignmentViews() {}

    public static LenientVarianceAssignmentView toLenientVarianceAssignmentView(LenientVarianceAssignment item) {
        return new LenientVarianceAssignmentView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getValueDate()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getContactEmail(), 64),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientVarianceAssignmentView> toLenientVarianceAssignmentViews(List<LenientVarianceAssignment> items) {
        List<LenientVarianceAssignmentView> views = new ArrayList<>();
        for (LenientVarianceAssignment item : items) {
            views.add(toLenientVarianceAssignmentView(item));
        }
        return views;
    }

    public static double sumLenientVarianceAssignmentView(LenientVarianceAssignmentView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedValueDate + parsedThreshold;
    }
}

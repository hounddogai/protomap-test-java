package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyVarianceTargetViews {
    private LegacyVarianceTargetViews() {}

    public static LegacyVarianceTargetView toLegacyVarianceTargetView(LegacyVarianceTarget item) {
        return new LegacyVarianceTargetView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getReviewer(),
                Integer.toString(item.getSequence()),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyVarianceTargetView> toLegacyVarianceTargetViews(List<LegacyVarianceTarget> items) {
        List<LegacyVarianceTargetView> views = new ArrayList<>();
        for (LegacyVarianceTarget item : items) {
            views.add(toLegacyVarianceTargetView(item));
        }
        return views;
    }

    public static double sumLegacyVarianceTargetView(LegacyVarianceTargetView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedSequence;
    }
}

package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientCommitmentBundleViews {
    private LenientCommitmentBundleViews() {}

    public static LenientCommitmentBundleView toLenientCommitmentBundleView(LenientCommitmentBundle item) {
        return new LenientCommitmentBundleView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientCommitmentBundleView> toLenientCommitmentBundleViews(List<LenientCommitmentBundle> items) {
        List<LenientCommitmentBundleView> views = new ArrayList<>();
        for (LenientCommitmentBundle item : items) {
            views.add(toLenientCommitmentBundleView(item));
        }
        return views;
    }

    public static double sumLenientCommitmentBundleView(LenientCommitmentBundleView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedCapacity + parsedRatio + (double) parsedDurationMinutes;
    }
}

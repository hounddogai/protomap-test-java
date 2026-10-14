package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientCommitmentCycleViews {
    private LenientCommitmentCycleViews() {}

    public static LenientCommitmentCycleView toLenientCommitmentCycleView(LenientCommitmentCycle item) {
        return new LenientCommitmentCycleView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getSegment(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getCurrency(), 64),
                Text.truncate(item.getReviewer(), 120),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getRegion(),
                item.getOwnerId(),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientCommitmentCycleView> toLenientCommitmentCycleViews(List<LenientCommitmentCycle> items) {
        List<LenientCommitmentCycleView> views = new ArrayList<>();
        for (LenientCommitmentCycle item : items) {
            views.add(toLenientCommitmentCycleView(item));
        }
        return views;
    }

    public static double sumLenientCommitmentCycleView(LenientCommitmentCycleView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedFxRate;
    }
}

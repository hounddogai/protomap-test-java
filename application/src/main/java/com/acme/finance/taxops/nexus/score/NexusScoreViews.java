package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusScoreViews {
    private NexusScoreViews() {}

    public static NexusScoreView toNexusScoreView(NexusScore item) {
        return new NexusScoreView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getWindowDays()),
                item.getChecksum(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusScoreView> toNexusScoreViews(List<NexusScore> items) {
        List<NexusScoreView> views = new ArrayList<>();
        for (NexusScore item : items) {
            views.add(toNexusScoreView(item));
        }
        return views;
    }

    public static double sumNexusScoreView(NexusScoreView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return parsedMargin + (double) parsedWindowDays + (double) parsedSequence;
    }
}

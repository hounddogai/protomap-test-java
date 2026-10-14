package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioNoticeViews {
    private ScenarioNoticeViews() {}

    public static ScenarioNoticeView toScenarioNoticeView(ScenarioNotice item) {
        return new ScenarioNoticeView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getLimit()),
                item.getLedgerCode(),
                Text.truncate(item.getNotes(), 40),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioNoticeView> toScenarioNoticeViews(List<ScenarioNotice> items) {
        List<ScenarioNoticeView> views = new ArrayList<>();
        for (ScenarioNotice item : items) {
            views.add(toScenarioNoticeView(item));
        }
        return views;
    }

    public static double sumScenarioNoticeView(ScenarioNoticeView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedWeight + (double) parsedLimit;
    }
}

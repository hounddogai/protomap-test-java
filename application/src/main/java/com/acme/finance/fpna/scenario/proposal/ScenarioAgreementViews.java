package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioAgreementViews {
    private ScenarioAgreementViews() {}

    public static ScenarioAgreementView toScenarioAgreementView(ScenarioAgreement item) {
        return new ScenarioAgreementView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getSegment(),
                Text.truncate(item.getDescription(), 80),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioAgreementView> toScenarioAgreementViews(List<ScenarioAgreement> items) {
        List<ScenarioAgreementView> views = new ArrayList<>();
        for (ScenarioAgreement item : items) {
            views.add(toScenarioAgreementView(item));
        }
        return views;
    }

    public static double sumScenarioAgreementView(ScenarioAgreementView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedExposure + parsedMinimum + parsedDiscount;
    }
}

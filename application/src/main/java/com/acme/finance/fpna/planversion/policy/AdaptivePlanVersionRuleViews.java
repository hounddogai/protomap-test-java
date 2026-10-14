package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptivePlanVersionRuleViews {
    private AdaptivePlanVersionRuleViews() {}

    public static AdaptivePlanVersionRuleView toAdaptivePlanVersionRuleView(AdaptivePlanVersionRule item) {
        return new AdaptivePlanVersionRuleView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getLedgerCode(),
                Text.truncate(item.getChecksum(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptivePlanVersionRuleView> toAdaptivePlanVersionRuleViews(List<AdaptivePlanVersionRule> items) {
        List<AdaptivePlanVersionRuleView> views = new ArrayList<>();
        for (AdaptivePlanVersionRule item : items) {
            views.add(toAdaptivePlanVersionRuleView(item));
        }
        return views;
    }

    public static double sumAdaptivePlanVersionRuleView(AdaptivePlanVersionRuleView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return parsedPrincipal;
    }
}

package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.investor.capitalcall.template.SeasonalCapitalCallTemplate;
import com.acme.finance.investor.capitalcall.template.SeasonalCapitalCallTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundRecordFromTemplateBridge {
    private FundRecordFromTemplateBridge() {}

    public static Map<String, Double> summarizeSeasonalCapitalCallTemplatesForRecord(List<SeasonalCapitalCallTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalCapitalCallTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FundRecord> deriveFundRecordsFromTemplate(List<SeasonalCapitalCallTemplate> items) {
        List<FundRecord> out = new ArrayList<>();
        for (SeasonalCapitalCallTemplate item : items) {
            FundRecord derived = FundRecords.newFundRecord(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankFundRecord(FundRecord item) {
        return SeasonalCapitalCallTemplatePolicies.normalizeSeasonalCapitalCallTemplateCode(item.getCode());
    }
}

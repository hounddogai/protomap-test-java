package com.acme.finance.investor.capitalcall.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects seasonal capital call templates. Empty fields match all. */
public record SeasonalCapitalCallTemplateQuery(String country, int minTenorDays, List<String> statuses, int limit) {
    public boolean matches(SeasonalCapitalCallTemplate item) {
        if (!"".equals(country) && !Text.normalize(item.getCountry()).equals(Text.normalize(country))) {
            return false;
        }
        if (item.getTenorDays() < minTenorDays) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<SeasonalCapitalCallTemplate> apply(List<SeasonalCapitalCallTemplate> items) {
        List<SeasonalCapitalCallTemplate> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}

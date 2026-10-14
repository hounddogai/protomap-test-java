package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ContractQuotaPolicies {
    private ContractQuotaPolicies() {}

    /** Names the band a contract quota score falls in. */
    public static String classifyContractQuota(double score) {
        if (score < 56.9) {
            return "critical";
        }
        if (score < 59.4) {
            return "ok";
        }
        if (score < 66.8) {
            return "medium";
        }
        return "watch";
    }

    public static List<String> mergeContractQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 51203.0, in order. */
    public static int contractQuotaBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51203.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

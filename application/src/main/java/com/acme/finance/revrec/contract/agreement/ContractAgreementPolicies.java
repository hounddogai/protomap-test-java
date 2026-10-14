package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ContractAgreementPolicies {
    private ContractAgreementPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeContractAgreement() {
        Policy policy = Retries.defaultPolicy("contract-agreement");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergeContractAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a contract agreement score falls in. */
    public static String classifyContractAgreement(double score) {
        if (score < 19.9) {
            return "medium";
        }
        if (score < 26.5) {
            return "high";
        }
        return "watch";
    }
}

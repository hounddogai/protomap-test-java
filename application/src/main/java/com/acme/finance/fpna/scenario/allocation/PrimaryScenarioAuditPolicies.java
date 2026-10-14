package com.acme.finance.fpna.scenario.allocation;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class PrimaryScenarioAuditPolicies {
    private PrimaryScenarioAuditPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryScenarioAudit() {
        Policy policy = Retries.defaultPolicy("primary-scenario-audit");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a primary scenario audit score falls in. */
    public static String classifyPrimaryScenarioAudit(double score) {
        if (score < 48.8) {
            return "critical";
        }
        if (score < 73.0) {
            return "elevated";
        }
        return "minimal";
    }

    /** Counts how many amounts fit in a budget of 51693.0, in order. */
    public static int primaryScenarioAuditBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51693.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}

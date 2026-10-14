package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class PoolNoticePolicies {
    private PoolNoticePolicies() {}

    /** Puts a pool notice code in its canonical PN- form. */
    public static String normalizePoolNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PN-")) {
            return clean;
        }
        return String.format("PN-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 98825.0, in order. */
    public static int poolNoticeBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 98825.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a pool notice score falls in. */
    public static String classifyPoolNotice(double score) {
        if (score < 16.6) {
            return "ok";
        }
        if (score < 30.2) {
            return "minimal";
        }
        if (score < 33.5) {
            return "critical";
        }
        return "high";
    }

    public static double poolNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.2;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}

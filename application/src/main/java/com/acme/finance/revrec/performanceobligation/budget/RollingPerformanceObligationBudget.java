package com.acme.finance.revrec.performanceobligation.budget;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A rolling performance obligation budget. Its code is unique within a tenant. */
public final class RollingPerformanceObligationBudget {
    private final String code;
    private String name;
    private final double margin;
    private final String title;
    private final double discount;
    private final Map<String, String> attributes;
    private int expiresAt;
    private final String reviewer;
    private double minimum;
    private final double principal;
    private final int attempts;
    private RollingPerformanceObligationBudgetStatus status;

    public RollingPerformanceObligationBudget(
            String code,
            String name,
            double margin,
            String title,
            double discount,
            Map<String, String> attributes,
            int expiresAt,
            String reviewer,
            double minimum,
            double principal,
            int attempts,
            RollingPerformanceObligationBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.title = title;
        this.discount = discount;
        this.attributes = attributes;
        this.expiresAt = expiresAt;
        this.reviewer = reviewer;
        this.minimum = minimum;
        this.principal = principal;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMargin() {
        return margin;
    }

    public String getTitle() {
        return title;
    }

    public double getDiscount() {
        return discount;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getAttempts() {
        return attempts;
    }

    public RollingPerformanceObligationBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(RollingPerformanceObligationBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingPerformanceObligationBudgetStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RollingPerformanceObligationBudgetStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == RollingPerformanceObligationBudgetStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingPerformanceObligationBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling performance obligation budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "rolling performance obligation budget", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double weightedVolume() {
        return Math.round((margin + discount) * 100.0) / 100.0;
    }

    public RollingPerformanceObligationBudget copy() {
        return new RollingPerformanceObligationBudget(
                code,
                name,
                margin,
                title,
                discount,
                attributes,
                expiresAt,
                reviewer,
                minimum,
                principal,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.text.Text;

/** One performance obligation policy, with what the planners need to act on it. */
public final class PerformanceObligationPolicy {
    private String code;
    private String name;
    private String checksum;
    private final String fiscalPeriod;
    private final String title;
    private int expiresAt;
    private final double budget;
    private final String description;
    private PerformanceObligationPolicyStatus status;

    public PerformanceObligationPolicy(
            String code,
            String name,
            String checksum,
            String fiscalPeriod,
            String title,
            int expiresAt,
            double budget,
            String description,
            PerformanceObligationPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.fiscalPeriod = fiscalPeriod;
        this.title = title;
        this.expiresAt = expiresAt;
        this.budget = budget;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getTitle() {
        return title;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getBudget() {
        return budget;
    }

    public String getDescription() {
        return description;
    }

    public PerformanceObligationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationPolicyStatus status) {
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

    public boolean canMoveTo(PerformanceObligationPolicyStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PerformanceObligationPolicyStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == PerformanceObligationPolicyStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == PerformanceObligationPolicyStatus.REOPENED || next == PerformanceObligationPolicyStatus.ARCHIVED;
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

    public void moveTo(PerformanceObligationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedTotal() {
        return Math.round(((double) expiresAt + budget) * 100.0) / 100.0;
    }

    public PerformanceObligationPolicy copy() {
        return new PerformanceObligationPolicy(
                code,
                name,
                checksum,
                fiscalPeriod,
                title,
                expiresAt,
                budget,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

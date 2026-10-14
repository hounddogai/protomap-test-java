package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.text.Text;

/** A period close metric as the period close team keeps it. */
public final class PeriodCloseMetric {
    private String code;
    private String name;
    private final double principal;
    private double ratio;
    private final String glAccount;
    private String externalRef;
    private final int limit;
    private final String category;
    private final String reviewer;
    private PeriodCloseMetricStatus status;

    public PeriodCloseMetric(
            String code,
            String name,
            double principal,
            double ratio,
            String glAccount,
            String externalRef,
            int limit,
            String category,
            String reviewer,
            PeriodCloseMetricStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.ratio = ratio;
        this.glAccount = glAccount;
        this.externalRef = externalRef;
        this.limit = limit;
        this.category = category;
        this.reviewer = reviewer;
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

    public double getPrincipal() {
        return principal;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getLimit() {
        return limit;
    }

    public String getCategory() {
        return category;
    }

    public String getReviewer() {
        return reviewer;
    }

    public PeriodCloseMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseMetricStatus status) {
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

    public boolean canMoveTo(PeriodCloseMetricStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PeriodCloseMetricStatus.IN_REVIEW || next == PeriodCloseMetricStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == PeriodCloseMetricStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == PeriodCloseMetricStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedVolume() {
        return Math.round(((double) limit + principal) * 100.0) / 100.0;
    }

    public PeriodCloseMetric copy() {
        return new PeriodCloseMetric(
                code,
                name,
                principal,
                ratio,
                glAccount,
                externalRef,
                limit,
                category,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

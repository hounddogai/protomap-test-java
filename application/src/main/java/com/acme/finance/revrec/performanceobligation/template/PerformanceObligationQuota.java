package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.text.Text;

/** A performance obligation quota. Its code is unique within a tenant. */
public final class PerformanceObligationQuota {
    private final String code;
    private final String name;
    private final String title;
    private final String segment;
    private final double margin;
    private int endsAt;
    private final String locale;
    private final int quantity;
    private PerformanceObligationQuotaStatus status;

    public PerformanceObligationQuota(
            String code,
            String name,
            String title,
            String segment,
            double margin,
            int endsAt,
            String locale,
            int quantity,
            PerformanceObligationQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.segment = segment;
        this.margin = margin;
        this.endsAt = endsAt;
        this.locale = locale;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public String getSegment() {
        return segment;
    }

    public double getMargin() {
        return margin;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getLocale() {
        return locale;
    }

    public int getQuantity() {
        return quantity;
    }

    public PerformanceObligationQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationQuotaStatus status) {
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

    public boolean canMoveTo(PerformanceObligationQuotaStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PerformanceObligationQuotaStatus.REOPENED || next == PerformanceObligationQuotaStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == PerformanceObligationQuotaStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) endsAt + (double) quantity) * 100.0) / 100.0;
    }

    public PerformanceObligationQuota copy() {
        return new PerformanceObligationQuota(code, name, title, segment, margin, endsAt, locale, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}

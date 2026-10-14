package com.acme.finance.revrec.performanceobligation.entry;

import com.acme.finance.kit.text.Text;

/** The record of a performance obligation group and its current status. */
public final class PerformanceObligationGroup {
    private final String code;
    private final String name;
    private final String segment;
    private final int attempts;
    private final String currency;
    private final int tenorDays;
    private final double ceiling;
    private final int quantity;
    private int expiresAt;
    private PerformanceObligationGroupStatus status;

    public PerformanceObligationGroup(
            String code,
            String name,
            String segment,
            int attempts,
            String currency,
            int tenorDays,
            double ceiling,
            int quantity,
            int expiresAt,
            PerformanceObligationGroupStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.attempts = attempts;
        this.currency = currency;
        this.tenorDays = tenorDays;
        this.ceiling = ceiling;
        this.quantity = quantity;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getCurrency() {
        return currency;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public PerformanceObligationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PerformanceObligationGroupStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PerformanceObligationGroupStatus.REVOKED || next == PerformanceObligationGroupStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netValue() {
        return Math.round(((double) attempts + ceiling) * 100.0) / 100.0;
    }

    public PerformanceObligationGroup copy() {
        return new PerformanceObligationGroup(
                code,
                name,
                segment,
                attempts,
                currency,
                tenorDays,
                ceiling,
                quantity,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}

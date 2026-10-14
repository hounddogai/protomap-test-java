package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a regional allocation metric and its current status. */
public final class RegionalAllocationMetric {
    private String code;
    private String title;
    private final int attempts;
    private int createdAt;
    private final int valueDate;
    private final int expiresAt;
    private final double principal;
    private final int sequence;
    private RegionalAllocationMetricStatus status;

    public RegionalAllocationMetric(
            String code,
            String title,
            int attempts,
            int createdAt,
            int valueDate,
            int expiresAt,
            double principal,
            int sequence,
            RegionalAllocationMetricStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.createdAt = createdAt;
        this.valueDate = valueDate;
        this.expiresAt = expiresAt;
        this.principal = principal;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getSequence() {
        return sequence;
    }

    public RegionalAllocationMetricStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalAllocationMetricStatus status) {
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

    public boolean canMoveTo(RegionalAllocationMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == RegionalAllocationMetricStatus.REVOKED || next == RegionalAllocationMetricStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == RegionalAllocationMetricStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalAllocationMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional allocation metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netLoad() {
        return Math.round(((double) createdAt - principal) * 100.0) / 100.0;
    }

    public RegionalAllocationMetric copy() {
        return new RegionalAllocationMetric(
                code,
                title,
                attempts,
                createdAt,
                valueDate,
                expiresAt,
                principal,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

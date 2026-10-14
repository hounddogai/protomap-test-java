package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.text.Text;

/** A spend limit audit. Its code is unique within a tenant. */
public final class SpendLimitAudit {
    private final String code;
    private final String label;
    private final String timezone;
    private final int graceDays;
    private final double weight;
    private final double interestRate;
    private int startsAt;
    private final String reviewer;
    private final String segment;
    private final int attempts;
    private SpendLimitAuditStatus status;

    public SpendLimitAudit(
            String code,
            String label,
            String timezone,
            int graceDays,
            double weight,
            double interestRate,
            int startsAt,
            String reviewer,
            String segment,
            int attempts,
            SpendLimitAuditStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.graceDays = graceDays;
        this.weight = weight;
        this.interestRate = interestRate;
        this.startsAt = startsAt;
        this.reviewer = reviewer;
        this.segment = segment;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getWeight() {
        return weight;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getSegment() {
        return segment;
    }

    public int getAttempts() {
        return attempts;
    }

    public SpendLimitAuditStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitAuditStatus status) {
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

    public boolean canMoveTo(SpendLimitAuditStatus next) {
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
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SpendLimitAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveTotal() {
        return Math.round((double) graceDays * (double) startsAt * 100.0) / 100.0;
    }

    public SpendLimitAudit copy() {
        return new SpendLimitAudit(
                code,
                label,
                timezone,
                graceDays,
                weight,
                interestRate,
                startsAt,
                reviewer,
                segment,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}

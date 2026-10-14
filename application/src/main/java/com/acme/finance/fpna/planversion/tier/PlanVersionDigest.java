package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.text.Text;

/** One plan version digest, with what the planners need to act on it. */
public final class PlanVersionDigest {
    private final String code;
    private String title;
    private final int priority;
    private String timezone;
    private final double interestRate;
    private final boolean active;
    private final String source;
    private final String unit;
    private final String description;
    private int graceDays;
    private final double budget;
    private PlanVersionDigestStatus status;

    public PlanVersionDigest(
            String code,
            String title,
            int priority,
            String timezone,
            double interestRate,
            boolean active,
            String source,
            String unit,
            String description,
            int graceDays,
            double budget,
            PlanVersionDigestStatus status) {
        this.code = code;
        this.title = title;
        this.priority = priority;
        this.timezone = timezone;
        this.interestRate = interestRate;
        this.active = active;
        this.source = source;
        this.unit = unit;
        this.description = description;
        this.graceDays = graceDays;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getPriority() {
        return priority;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isActive() {
        return active;
    }

    public String getSource() {
        return source;
    }

    public String getUnit() {
        return unit;
    }

    public String getDescription() {
        return description;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getBudget() {
        return budget;
    }

    public PlanVersionDigestStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionDigestStatus status) {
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

    public boolean canMoveTo(PlanVersionDigestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PlanVersionDigestStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == PlanVersionDigestStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == PlanVersionDigestStatus.REOPENED || next == PlanVersionDigestStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == PlanVersionDigestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveVolume() {
        return Math.round((interestRate + (double) priority) * 100.0) / 100.0;
    }

    public PlanVersionDigest copy() {
        return new PlanVersionDigest(
                code,
                title,
                priority,
                timezone,
                interestRate,
                active,
                source,
                unit,
                description,
                graceDays,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

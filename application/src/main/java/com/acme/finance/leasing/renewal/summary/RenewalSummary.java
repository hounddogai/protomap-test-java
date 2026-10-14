package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.text.Text;

/** One renewal summary, with what the planners need to act on it. */
public final class RenewalSummary {
    private String code;
    private String name;
    private int updatedAt;
    private final int endsAt;
    private int attempts;
    private final double margin;
    private final double ceiling;
    private final int priority;
    private RenewalSummaryStatus status;

    public RenewalSummary(
            String code,
            String name,
            int updatedAt,
            int endsAt,
            int attempts,
            double margin,
            double ceiling,
            int priority,
            RenewalSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.endsAt = endsAt;
        this.attempts = attempts;
        this.margin = margin;
        this.ceiling = ceiling;
        this.priority = priority;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getMargin() {
        return margin;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getPriority() {
        return priority;
    }

    public RenewalSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RenewalSummaryStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RenewalSummaryStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == RenewalSummaryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RenewalSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedLoad() {
        return Math.round(((double) updatedAt - (double) endsAt) * 100.0) / 100.0;
    }

    public RenewalSummary copy() {
        return new RenewalSummary(code, name, updatedAt, endsAt, attempts, margin, ceiling, priority, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}

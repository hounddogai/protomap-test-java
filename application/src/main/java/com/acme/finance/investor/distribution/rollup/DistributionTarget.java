package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.text.Text;

/** One distribution target, with what the planners need to act on it. */
public final class DistributionTarget {
    private String code;
    private final String title;
    private String summary;
    private final boolean visible;
    private final int tenorDays;
    private final double amount;
    private final int priority;
    private DistributionTargetStatus status;

    public DistributionTarget(
            String code,
            String title,
            String summary,
            boolean visible,
            int tenorDays,
            double amount,
            int priority,
            DistributionTargetStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.visible = visible;
        this.tenorDays = tenorDays;
        this.amount = amount;
        this.priority = priority;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getAmount() {
        return amount;
    }

    public int getPriority() {
        return priority;
    }

    public DistributionTargetStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionTargetStatus status) {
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

    public boolean canMoveTo(DistributionTargetStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DistributionTargetStatus.PENDING || next == DistributionTargetStatus.ACTIVE;
            }
            case PENDING -> {
                return next == DistributionTargetStatus.ACTIVE || next == DistributionTargetStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == DistributionTargetStatus.SUSPENDED || next == DistributionTargetStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DistributionTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "distribution target", code);
    }

    public double effectiveVolume() {
        return Math.round((double) priority * amount * 100.0) / 100.0;
    }

    public DistributionTarget copy() {
        return new DistributionTarget(code, title, summary, visible, tenorDays, amount, priority, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

package com.acme.finance.taxops.withholding.reservation;

import com.acme.finance.kit.text.Text;

/** A seasonal withholding milestone as the withholding team keeps it. */
public final class SeasonalWithholdingMilestone {
    private final String code;
    private final String title;
    private final boolean approved;
    private int startsAt;
    private final String counterparty;
    private final int priority;
    private final int attempts;
    private SeasonalWithholdingMilestoneStatus status;

    public SeasonalWithholdingMilestone(
            String code,
            String title,
            boolean approved,
            int startsAt,
            String counterparty,
            int priority,
            int attempts,
            SeasonalWithholdingMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.approved = approved;
        this.startsAt = startsAt;
        this.counterparty = counterparty;
        this.priority = priority;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getPriority() {
        return priority;
    }

    public int getAttempts() {
        return attempts;
    }

    public SeasonalWithholdingMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalWithholdingMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalWithholdingMilestoneStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalWithholdingMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal withholding milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netExposure() {
        return Math.round(((double) priority + (double) attempts) * 100.0) / 100.0;
    }

    public SeasonalWithholdingMilestone copy() {
        return new SeasonalWithholdingMilestone(
                code,
                title,
                approved,
                startsAt,
                counterparty,
                priority,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

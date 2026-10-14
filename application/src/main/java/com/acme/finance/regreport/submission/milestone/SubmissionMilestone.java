package com.acme.finance.regreport.submission.milestone;

import com.acme.finance.kit.text.Text;

/** A submission milestone. Its code is unique within a tenant. */
public final class SubmissionMilestone {
    private final String code;
    private final String name;
    private final String region;
    private final String counterparty;
    private final int priority;
    private SubmissionMilestoneStatus status;

    public SubmissionMilestone(
            String code,
            String name,
            String region,
            String counterparty,
            int priority,
            SubmissionMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.counterparty = counterparty;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getPriority() {
        return priority;
    }

    public SubmissionMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionMilestoneStatus status) {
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

    public boolean canMoveTo(SubmissionMilestoneStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == SubmissionMilestoneStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SubmissionMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "submission milestone", code);
    }

    public double measuredValue() {
        return (double) priority;
    }

    public SubmissionMilestone copy() {
        return new SubmissionMilestone(code, name, region, counterparty, priority, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

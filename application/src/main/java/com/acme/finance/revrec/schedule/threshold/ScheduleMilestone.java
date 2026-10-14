package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.text.Text;

/** A schedule milestone. Its code is unique within a tenant. */
public final class ScheduleMilestone {
    private final String code;
    private final String label;
    private final double weight;
    private final String reviewer;
    private final String contactEmail;
    private final double maximum;
    private final int limit;
    private final String glAccount;
    private ScheduleMilestoneStatus status;

    public ScheduleMilestone(
            String code,
            String label,
            double weight,
            String reviewer,
            String contactEmail,
            double maximum,
            int limit,
            String glAccount,
            ScheduleMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.reviewer = reviewer;
        this.contactEmail = contactEmail;
        this.maximum = maximum;
        this.limit = limit;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getWeight() {
        return weight;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getLimit() {
        return limit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public ScheduleMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleMilestoneStatus status) {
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

    public boolean canMoveTo(ScheduleMilestoneStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScheduleMilestoneStatus.RESOLVED || next == ScheduleMilestoneStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == ScheduleMilestoneStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == ScheduleMilestoneStatus.REOPENED;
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

    public void moveTo(ScheduleMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netVolume() {
        return Math.round(((double) limit + weight) * 100.0) / 100.0;
    }

    public ScheduleMilestone copy() {
        return new ScheduleMilestone(code, label, weight, reviewer, contactEmail, maximum, limit, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

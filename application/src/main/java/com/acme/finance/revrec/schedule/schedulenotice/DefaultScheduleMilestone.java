package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.text.Text;

/** A default schedule milestone. Its code is unique within a tenant. */
public final class DefaultScheduleMilestone {
    private final String code;
    private String label;
    private String notes;
    private double score;
    private final String category;
    private int durationMinutes;
    private final double cost;
    private int startsAt;
    private final String glAccount;
    private DefaultScheduleMilestoneStatus status;

    public DefaultScheduleMilestone(
            String code,
            String label,
            String notes,
            double score,
            String category,
            int durationMinutes,
            double cost,
            int startsAt,
            String glAccount,
            DefaultScheduleMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.score = score;
        this.category = category;
        this.durationMinutes = durationMinutes;
        this.cost = cost;
        this.startsAt = startsAt;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getCategory() {
        return category;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getCost() {
        return cost;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public DefaultScheduleMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultScheduleMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultScheduleMilestoneStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == DefaultScheduleMilestoneStatus.DONE;
            }
            case DONE -> {
                return next == DefaultScheduleMilestoneStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(DefaultScheduleMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default schedule milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netVolume() {
        return Math.round(cost * (double) durationMinutes * 100.0) / 100.0;
    }

    public DefaultScheduleMilestone copy() {
        return new DefaultScheduleMilestone(
                code,
                label,
                notes,
                score,
                category,
                durationMinutes,
                cost,
                startsAt,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}

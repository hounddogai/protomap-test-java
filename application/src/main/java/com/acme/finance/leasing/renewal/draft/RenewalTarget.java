package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.text.Text;

/** A renewal target as the renewal team keeps it. */
public final class RenewalTarget {
    private String code;
    private final String title;
    private final double interestRate;
    private int expiresAt;
    private String summary;
    private final int sequence;
    private double weight;
    private final int windowDays;
    private String notes;
    private final int priority;
    private RenewalTargetStatus status;

    public RenewalTarget(
            String code,
            String title,
            double interestRate,
            int expiresAt,
            String summary,
            int sequence,
            double weight,
            int windowDays,
            String notes,
            int priority,
            RenewalTargetStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.expiresAt = expiresAt;
        this.summary = summary;
        this.sequence = sequence;
        this.weight = weight;
        this.windowDays = windowDays;
        this.notes = notes;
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

    public double getInterestRate() {
        return interestRate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getSequence() {
        return sequence;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getPriority() {
        return priority;
    }

    public RenewalTargetStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalTargetStatus status) {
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

    public boolean canMoveTo(RenewalTargetStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == RenewalTargetStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == RenewalTargetStatus.REOPENED || next == RenewalTargetStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == RenewalTargetStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RenewalTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedLoad() {
        return Math.round((double) sequence * interestRate * 100.0) / 100.0;
    }

    public RenewalTarget copy() {
        return new RenewalTarget(
                code,
                title,
                interestRate,
                expiresAt,
                summary,
                sequence,
                weight,
                windowDays,
                notes,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

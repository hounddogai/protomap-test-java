package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.text.Text;

/** One adaptive driver window, with what the planners need to act on it. */
public final class AdaptiveDriverWindow {
    private String code;
    private final String label;
    private String entityCode;
    private String notes;
    private final String summary;
    private final double interestRate;
    private int revision;
    private final double cost;
    private AdaptiveDriverWindowStatus status;

    public AdaptiveDriverWindow(
            String code,
            String label,
            String entityCode,
            String notes,
            String summary,
            double interestRate,
            int revision,
            double cost,
            AdaptiveDriverWindowStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.notes = notes;
        this.summary = summary;
        this.interestRate = interestRate;
        this.revision = revision;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getSummary() {
        return summary;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getCost() {
        return cost;
    }

    public AdaptiveDriverWindowStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveDriverWindowStatus status) {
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

    public boolean canMoveTo(AdaptiveDriverWindowStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AdaptiveDriverWindowStatus.RESOLVED || next == AdaptiveDriverWindowStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == AdaptiveDriverWindowStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveDriverWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive driver window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round((interestRate - (double) revision) * 100.0) / 100.0;
    }

    public AdaptiveDriverWindow copy() {
        return new AdaptiveDriverWindow(code, label, entityCode, notes, summary, interestRate, revision, cost, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.text.Text;

/** A elimination preference as the elimination team keeps it. */
public final class EliminationPreference {
    private final String code;
    private final String title;
    private final double budget;
    private final String notes;
    private int endsAt;
    private final String entityCode;
    private final String segment;
    private EliminationPreferenceStatus status;

    public EliminationPreference(
            String code,
            String title,
            double budget,
            String notes,
            int endsAt,
            String entityCode,
            String segment,
            EliminationPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.notes = notes;
        this.endsAt = endsAt;
        this.entityCode = entityCode;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public String getNotes() {
        return notes;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getSegment() {
        return segment;
    }

    public EliminationPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationPreferenceStatus status) {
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

    public boolean canMoveTo(EliminationPreferenceStatus next) {
        switch (status) {
            case IDLE -> {
                return next == EliminationPreferenceStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == EliminationPreferenceStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(EliminationPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "elimination preference", code);
    }

    public double adjustedLoad() {
        return Math.round((budget + (double) endsAt) * 100.0) / 100.0;
    }

    public EliminationPreference copy() {
        return new EliminationPreference(code, title, budget, notes, endsAt, entityCode, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}

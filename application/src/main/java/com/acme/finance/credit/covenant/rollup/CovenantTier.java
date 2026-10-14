package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.text.Text;

/** The record of a covenant tier and its current status. */
public final class CovenantTier {
    private final String code;
    private final String label;
    private final double maximum;
    private final double ceiling;
    private int updatedAt;
    private final int tenorDays;
    private final String notes;
    private final int startsAt;
    private final int windowDays;
    private int revision;
    private final double score;
    private CovenantTierStatus status;

    public CovenantTier(
            String code,
            String label,
            double maximum,
            double ceiling,
            int updatedAt,
            int tenorDays,
            String notes,
            int startsAt,
            int windowDays,
            int revision,
            double score,
            CovenantTierStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.ceiling = ceiling;
        this.updatedAt = updatedAt;
        this.tenorDays = tenorDays;
        this.notes = notes;
        this.startsAt = startsAt;
        this.windowDays = windowDays;
        this.revision = revision;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getNotes() {
        return notes;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getScore() {
        return score;
    }

    public CovenantTierStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantTierStatus status) {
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

    public boolean canMoveTo(CovenantTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CovenantTierStatus.REVOKED;
            }
            case GRANTED -> {
                return next == CovenantTierStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == CovenantTierStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CovenantTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "covenant tier", code);
    }

    public double netValue() {
        return Math.round(((double) tenorDays + (double) revision) * 100.0) / 100.0;
    }

    public CovenantTier copy() {
        return new CovenantTier(
                code,
                label,
                maximum,
                ceiling,
                updatedAt,
                tenorDays,
                notes,
                startsAt,
                windowDays,
                revision,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

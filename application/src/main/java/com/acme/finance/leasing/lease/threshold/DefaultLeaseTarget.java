package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a default lease target and its current status. */
public final class DefaultLeaseTarget {
    private String code;
    private String label;
    private final int durationMinutes;
    private String glAccount;
    private String unit;
    private final double score;
    private final int tenorDays;
    private final String source;
    private final String description;
    private final String notes;
    private final String segment;
    private DefaultLeaseTargetStatus status;

    public DefaultLeaseTarget(
            String code,
            String label,
            int durationMinutes,
            String glAccount,
            String unit,
            double score,
            int tenorDays,
            String source,
            String description,
            String notes,
            String segment,
            DefaultLeaseTargetStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.glAccount = glAccount;
        this.unit = unit;
        this.score = score;
        this.tenorDays = tenorDays;
        this.source = source;
        this.description = description;
        this.notes = notes;
        this.segment = segment;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getScore() {
        return score;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getSource() {
        return source;
    }

    public String getDescription() {
        return description;
    }

    public String getNotes() {
        return notes;
    }

    public String getSegment() {
        return segment;
    }

    public DefaultLeaseTargetStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultLeaseTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultLeaseTargetStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == DefaultLeaseTargetStatus.PUBLISHED || next == DefaultLeaseTargetStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultLeaseTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default lease target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveTotal() {
        return Math.round(((double) tenorDays - (double) durationMinutes) * 100.0) / 100.0;
    }

    public DefaultLeaseTarget copy() {
        return new DefaultLeaseTarget(
                code,
                label,
                durationMinutes,
                glAccount,
                unit,
                score,
                tenorDays,
                source,
                description,
                notes,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

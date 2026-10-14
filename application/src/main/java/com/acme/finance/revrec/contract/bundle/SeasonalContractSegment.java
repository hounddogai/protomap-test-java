package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal contract segment and its current status. */
public final class SeasonalContractSegment {
    private String code;
    private String label;
    private String contactEmail;
    private int revision;
    private final double ratio;
    private String unit;
    private final double score;
    private SeasonalContractSegmentStatus status;

    public SeasonalContractSegment(
            String code,
            String label,
            String contactEmail,
            int revision,
            double ratio,
            String unit,
            double score,
            SeasonalContractSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.revision = revision;
        this.ratio = ratio;
        this.unit = unit;
        this.score = score;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getRatio() {
        return ratio;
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

    public SeasonalContractSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalContractSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalContractSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == SeasonalContractSegmentStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == SeasonalContractSegmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == SeasonalContractSegmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalContractSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal contract segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "seasonal contract segment", code);
    }

    public double netValue() {
        return Math.round((score + (double) revision) * 100.0) / 100.0;
    }

    public SeasonalContractSegment copy() {
        return new SeasonalContractSegment(code, label, contactEmail, revision, ratio, unit, score, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

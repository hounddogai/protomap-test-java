package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.text.Text;

/** A exposure record as the exposure team keeps it. */
public final class ExposureRecord {
    private final String code;
    private final String label;
    private final double score;
    private final double maximum;
    private final String title;
    private ExposureRecordStatus status;

    public ExposureRecord(
            String code,
            String label,
            double score,
            double maximum,
            String title,
            ExposureRecordStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.maximum = maximum;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getTitle() {
        return title;
    }

    public ExposureRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureRecordStatus status) {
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

    public boolean canMoveTo(ExposureRecordStatus next) {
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
                return next == ExposureRecordStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ExposureRecordStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ExposureRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedExposure() {
        return Math.round(maximum * score * 100.0) / 100.0;
    }

    public ExposureRecord copy() {
        return new ExposureRecord(code, label, score, maximum, title, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

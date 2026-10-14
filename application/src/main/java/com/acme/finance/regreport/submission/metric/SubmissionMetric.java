package com.acme.finance.regreport.submission.metric;

import com.acme.finance.kit.text.Text;

/** A submission metric. Its code is unique within a tenant. */
public final class SubmissionMetric {
    private String code;
    private final String label;
    private String ownerId;
    private String notes;
    private final int durationMinutes;
    private SubmissionMetricStatus status;

    public SubmissionMetric(
            String code,
            String label,
            String ownerId,
            String notes,
            int durationMinutes,
            SubmissionMetricStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.notes = notes;
        this.durationMinutes = durationMinutes;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public SubmissionMetricStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionMetricStatus status) {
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

    public boolean canMoveTo(SubmissionMetricStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == SubmissionMetricStatus.FAILED;
            }
            case DONE -> {
                return next == SubmissionMetricStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(SubmissionMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public SubmissionMetric copy() {
        return new SubmissionMetric(code, label, ownerId, notes, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

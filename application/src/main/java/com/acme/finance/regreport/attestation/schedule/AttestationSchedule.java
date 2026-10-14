package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.text.Text;

/** A attestation schedule. Its code is unique within a tenant. */
public final class AttestationSchedule {
    private String code;
    private String label;
    private final int capacity;
    private int windowDays;
    private final boolean archived;
    private final double threshold;
    private int valueDate;
    private AttestationScheduleStatus status;

    public AttestationSchedule(
            String code,
            String label,
            int capacity,
            int windowDays,
            boolean archived,
            double threshold,
            int valueDate,
            AttestationScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.windowDays = windowDays;
        this.archived = archived;
        this.threshold = threshold;
        this.valueDate = valueDate;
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

    public int getCapacity() {
        return capacity;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public AttestationScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationScheduleStatus status) {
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

    public boolean canMoveTo(AttestationScheduleStatus next) {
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
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == AttestationScheduleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AttestationScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "attestation schedule", code);
    }

    public double adjustedVolume() {
        return Math.round((double) capacity * (double) windowDays * 100.0) / 100.0;
    }

    public AttestationSchedule copy() {
        return new AttestationSchedule(code, label, capacity, windowDays, archived, threshold, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}

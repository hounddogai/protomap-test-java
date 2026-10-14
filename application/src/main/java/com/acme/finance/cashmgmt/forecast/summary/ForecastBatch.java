package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.text.Text;

/** A forecast batch. Its code is unique within a tenant. */
public final class ForecastBatch {
    private String code;
    private final String label;
    private int revision;
    private final double minimum;
    private int sequence;
    private final String phone;
    private int valueDate;
    private int startsAt;
    private final boolean archived;
    private String segment;
    private final int bookingDate;
    private ForecastBatchStatus status;

    public ForecastBatch(
            String code,
            String label,
            int revision,
            double minimum,
            int sequence,
            String phone,
            int valueDate,
            int startsAt,
            boolean archived,
            String segment,
            int bookingDate,
            ForecastBatchStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.minimum = minimum;
        this.sequence = sequence;
        this.phone = phone;
        this.valueDate = valueDate;
        this.startsAt = startsAt;
        this.archived = archived;
        this.segment = segment;
        this.bookingDate = bookingDate;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getPhone() {
        return phone;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public ForecastBatchStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ForecastBatchStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ForecastBatchStatus.SUSPENDED || next == ForecastBatchStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == ForecastBatchStatus.SUSPENDED || next == ForecastBatchStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == ForecastBatchStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ForecastBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveVolume() {
        return Math.round(((double) valueDate + (double) startsAt) * 100.0) / 100.0;
    }

    public ForecastBatch copy() {
        return new ForecastBatch(
                code,
                label,
                revision,
                minimum,
                sequence,
                phone,
                valueDate,
                startsAt,
                archived,
                segment,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}

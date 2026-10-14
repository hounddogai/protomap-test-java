package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.text.Text;

/** The record of a batched rating batch and its current status. */
public final class BatchedRatingBatch {
    private final String code;
    private final String name;
    private String ledgerCode;
    private final int durationMinutes;
    private String channel;
    private final double maximum;
    private final String unit;
    private double margin;
    private final String label;
    private BatchedRatingBatchStatus status;

    public BatchedRatingBatch(
            String code,
            String name,
            String ledgerCode,
            int durationMinutes,
            String channel,
            double maximum,
            String unit,
            double margin,
            String label,
            BatchedRatingBatchStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.durationMinutes = durationMinutes;
        this.channel = channel;
        this.maximum = maximum;
        this.unit = unit;
        this.margin = margin;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getUnit() {
        return unit;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getLabel() {
        return label;
    }

    public BatchedRatingBatchStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedRatingBatchStatus status) {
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

    public boolean canMoveTo(BatchedRatingBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BatchedRatingBatchStatus.GRANTED || next == BatchedRatingBatchStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedRatingBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched rating batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedValue() {
        return Math.round((maximum - margin) * 100.0) / 100.0;
    }

    public BatchedRatingBatch copy() {
        return new BatchedRatingBatch(
                code,
                name,
                ledgerCode,
                durationMinutes,
                channel,
                maximum,
                unit,
                margin,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}

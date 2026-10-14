package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.text.Text;

/** One receipt batch, with what the planners need to act on it. */
public final class ReceiptBatch {
    private String code;
    private final String title;
    private String timezone;
    private final String ownerId;
    private final double discount;
    private final int valueDate;
    private final String source;
    private double exposure;
    private final boolean archived;
    private ReceiptBatchStatus status;

    public ReceiptBatch(
            String code,
            String title,
            String timezone,
            String ownerId,
            double discount,
            int valueDate,
            String source,
            double exposure,
            boolean archived,
            ReceiptBatchStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.ownerId = ownerId;
        this.discount = discount;
        this.valueDate = valueDate;
        this.source = source;
        this.exposure = exposure;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getDiscount() {
        return discount;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getSource() {
        return source;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public boolean isArchived() {
        return archived;
    }

    public ReceiptBatchStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptBatchStatus status) {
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

    public boolean canMoveTo(ReceiptBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ReceiptBatchStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedValue() {
        return Math.round((discount + exposure) * 100.0) / 100.0;
    }

    public ReceiptBatch copy() {
        return new ReceiptBatch(
                code,
                title,
                timezone,
                ownerId,
                discount,
                valueDate,
                source,
                exposure,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive rating record and its current status. */
public final class AdaptiveRatingRecord {
    private String code;
    private String name;
    private final String costCenter;
    private final String invoiceRef;
    private int sequence;
    private final String country;
    private int expiresAt;
    private AdaptiveRatingRecordStatus status;

    public AdaptiveRatingRecord(
            String code,
            String name,
            String costCenter,
            String invoiceRef,
            int sequence,
            String country,
            int expiresAt,
            AdaptiveRatingRecordStatus status) {
        this.code = code;
        this.name = name;
        this.costCenter = costCenter;
        this.invoiceRef = invoiceRef;
        this.sequence = sequence;
        this.country = country;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getCountry() {
        return country;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public AdaptiveRatingRecordStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveRatingRecordStatus status) {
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

    public boolean canMoveTo(AdaptiveRatingRecordStatus next) {
        switch (status) {
            case NEW -> {
                return next == AdaptiveRatingRecordStatus.QUEUED || next == AdaptiveRatingRecordStatus.FAILED;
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
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == AdaptiveRatingRecordStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveRatingRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive rating record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "adaptive rating record", code);
    }

    public double weightedTotal() {
        return Math.round(((double) sequence - (double) expiresAt) * 100.0) / 100.0;
    }

    public AdaptiveRatingRecord copy() {
        return new AdaptiveRatingRecord(code, name, costCenter, invoiceRef, sequence, country, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

package com.acme.finance.leasing.renewal.review;

import com.acme.finance.kit.text.Text;

/** A pending renewal checkpoint. Its code is unique within a tenant. */
public final class PendingRenewalCheckpoint {
    private final String code;
    private String name;
    private int sequence;
    private String locale;
    private int createdAt;
    private final double discount;
    private String segment;
    private PendingRenewalCheckpointStatus status;

    public PendingRenewalCheckpoint(
            String code,
            String name,
            int sequence,
            String locale,
            int createdAt,
            double discount,
            String segment,
            PendingRenewalCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.sequence = sequence;
        this.locale = locale;
        this.createdAt = createdAt;
        this.discount = discount;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getDiscount() {
        return discount;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public PendingRenewalCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PendingRenewalCheckpointStatus status) {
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

    public boolean canMoveTo(PendingRenewalCheckpointStatus next) {
        switch (status) {
            case NEW -> {
                return next == PendingRenewalCheckpointStatus.QUEUED;
            }
            case QUEUED -> {
                return next == PendingRenewalCheckpointStatus.RUNNING;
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
                return next == PendingRenewalCheckpointStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PendingRenewalCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending renewal checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "pending renewal checkpoint", code);
    }

    public double projectedValue() {
        return Math.round(discount * (double) sequence * 100.0) / 100.0;
    }

    public PendingRenewalCheckpoint copy() {
        return new PendingRenewalCheckpoint(code, name, sequence, locale, createdAt, discount, segment, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}

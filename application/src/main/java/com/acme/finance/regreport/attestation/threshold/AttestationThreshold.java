package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.text.Text;

/** A attestation threshold. Its code is unique within a tenant. */
public final class AttestationThreshold {
    private String code;
    private String title;
    private final int batchSize;
    private final boolean archived;
    private double ceiling;
    private final int quantity;
    private final double amount;
    private final String ownerId;
    private String timezone;
    private final String region;
    private final double ratio;
    private AttestationThresholdStatus status;

    public AttestationThreshold(
            String code,
            String title,
            int batchSize,
            boolean archived,
            double ceiling,
            int quantity,
            double amount,
            String ownerId,
            String timezone,
            String region,
            double ratio,
            AttestationThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.archived = archived;
        this.ceiling = ceiling;
        this.quantity = quantity;
        this.amount = amount;
        this.ownerId = ownerId;
        this.timezone = timezone;
        this.region = region;
        this.ratio = ratio;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAmount() {
        return amount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getRegion() {
        return region;
    }

    public double getRatio() {
        return ratio;
    }

    public AttestationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AttestationThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == AttestationThresholdStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AttestationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedLoad() {
        return Math.round((ceiling - (double) batchSize) * 100.0) / 100.0;
    }

    public AttestationThreshold copy() {
        return new AttestationThreshold(
                code,
                title,
                batchSize,
                archived,
                ceiling,
                quantity,
                amount,
                ownerId,
                timezone,
                region,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

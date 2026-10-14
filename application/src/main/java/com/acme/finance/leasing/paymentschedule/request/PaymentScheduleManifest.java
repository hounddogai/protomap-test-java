package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.kit.text.Text;

/** The record of a payment schedule manifest and its current status. */
public final class PaymentScheduleManifest {
    private final String code;
    private final String label;
    private final double minimum;
    private final int tenorDays;
    private String externalRef;
    private String contactEmail;
    private final int batchSize;
    private final String entityCode;
    private final String currency;
    private int endsAt;
    private final String region;
    private PaymentScheduleManifestStatus status;

    public PaymentScheduleManifest(
            String code,
            String label,
            double minimum,
            int tenorDays,
            String externalRef,
            String contactEmail,
            int batchSize,
            String entityCode,
            String currency,
            int endsAt,
            String region,
            PaymentScheduleManifestStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.tenorDays = tenorDays;
        this.externalRef = externalRef;
        this.contactEmail = contactEmail;
        this.batchSize = batchSize;
        this.entityCode = entityCode;
        this.currency = currency;
        this.endsAt = endsAt;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getCurrency() {
        return currency;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getRegion() {
        return region;
    }

    public PaymentScheduleManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleManifestStatus status) {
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

    public boolean canMoveTo(PaymentScheduleManifestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PaymentScheduleManifestStatus.IN_REVIEW || next == PaymentScheduleManifestStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PaymentScheduleManifestStatus.REOPENED || next == PaymentScheduleManifestStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedExposure() {
        return Math.round((double) tenorDays * minimum * 100.0) / 100.0;
    }

    public PaymentScheduleManifest copy() {
        return new PaymentScheduleManifest(
                code,
                label,
                minimum,
                tenorDays,
                externalRef,
                contactEmail,
                batchSize,
                entityCode,
                currency,
                endsAt,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

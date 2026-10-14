package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.text.Text;

/** A attestation quota as the attestation team keeps it. */
public final class AttestationQuota {
    private final String code;
    private final String title;
    private int endsAt;
    private final String ownerId;
    private final String contactEmail;
    private final String notes;
    private final String summary;
    private final double maximum;
    private final double weight;
    private final String country;
    private AttestationQuotaStatus status;

    public AttestationQuota(
            String code,
            String title,
            int endsAt,
            String ownerId,
            String contactEmail,
            String notes,
            String summary,
            double maximum,
            double weight,
            String country,
            AttestationQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.ownerId = ownerId;
        this.contactEmail = contactEmail;
        this.notes = notes;
        this.summary = summary;
        this.maximum = maximum;
        this.weight = weight;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getNotes() {
        return notes;
    }

    public String getSummary() {
        return summary;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getWeight() {
        return weight;
    }

    public String getCountry() {
        return country;
    }

    public AttestationQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AttestationQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AttestationQuotaStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == AttestationQuotaStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == AttestationQuotaStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AttestationQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "attestation quota", code);
    }

    public double projectedExposure() {
        return Math.round((maximum - (double) endsAt) * 100.0) / 100.0;
    }

    public AttestationQuota copy() {
        return new AttestationQuota(
                code,
                title,
                endsAt,
                ownerId,
                contactEmail,
                notes,
                summary,
                maximum,
                weight,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.text.Text;

/** A attestation draft. Its code is unique within a tenant. */
public final class AttestationDraft {
    private final String code;
    private String name;
    private int durationMinutes;
    private final String checksum;
    private final String timezone;
    private final String region;
    private final int limit;
    private final String currency;
    private final String contactEmail;
    private final int capacity;
    private AttestationDraftStatus status;

    public AttestationDraft(
            String code,
            String name,
            int durationMinutes,
            String checksum,
            String timezone,
            String region,
            int limit,
            String currency,
            String contactEmail,
            int capacity,
            AttestationDraftStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.checksum = checksum;
        this.timezone = timezone;
        this.region = region;
        this.limit = limit;
        this.currency = currency;
        this.contactEmail = contactEmail;
        this.capacity = capacity;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getRegion() {
        return region;
    }

    public int getLimit() {
        return limit;
    }

    public String getCurrency() {
        return currency;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getCapacity() {
        return capacity;
    }

    public AttestationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationDraftStatus status) {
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

    public boolean canMoveTo(AttestationDraftStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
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

    public void moveTo(AttestationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netLoad() {
        return Math.round(((double) durationMinutes + (double) capacity) * 100.0) / 100.0;
    }

    public AttestationDraft copy() {
        return new AttestationDraft(
                code,
                name,
                durationMinutes,
                checksum,
                timezone,
                region,
                limit,
                currency,
                contactEmail,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.text.Text;

/** A fallback attestation threshold as the attestation team keeps it. */
public final class FallbackAttestationThreshold {
    private final String code;
    private final String title;
    private final String contactEmail;
    private final double margin;
    private final int durationMinutes;
    private final String ownerId;
    private final String source;
    private int version;
    private final int limit;
    private FallbackAttestationThresholdStatus status;

    public FallbackAttestationThreshold(
            String code,
            String title,
            String contactEmail,
            double margin,
            int durationMinutes,
            String ownerId,
            String source,
            int version,
            int limit,
            FallbackAttestationThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.margin = margin;
        this.durationMinutes = durationMinutes;
        this.ownerId = ownerId;
        this.source = source;
        this.version = version;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getMargin() {
        return margin;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getSource() {
        return source;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getLimit() {
        return limit;
    }

    public FallbackAttestationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackAttestationThresholdStatus status) {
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

    public boolean canMoveTo(FallbackAttestationThresholdStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FallbackAttestationThresholdStatus.REVOKED || next == FallbackAttestationThresholdStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == FallbackAttestationThresholdStatus.REVOKED || next == FallbackAttestationThresholdStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == FallbackAttestationThresholdStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackAttestationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback attestation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedLoad() {
        return Math.round((double) version * (double) durationMinutes * 100.0) / 100.0;
    }

    public FallbackAttestationThreshold copy() {
        return new FallbackAttestationThreshold(
                code,
                title,
                contactEmail,
                margin,
                durationMinutes,
                ownerId,
                source,
                version,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}

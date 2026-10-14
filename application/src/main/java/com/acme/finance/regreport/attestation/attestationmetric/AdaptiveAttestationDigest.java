package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive attestation digest and its current status. */
public final class AdaptiveAttestationDigest {
    private String code;
    private String title;
    private final boolean active;
    private final int durationMinutes;
    private int graceDays;
    private int limit;
    private final String ledgerCode;
    private final String ownerId;
    private final String currency;
    private AdaptiveAttestationDigestStatus status;

    public AdaptiveAttestationDigest(
            String code,
            String title,
            boolean active,
            int durationMinutes,
            int graceDays,
            int limit,
            String ledgerCode,
            String ownerId,
            String currency,
            AdaptiveAttestationDigestStatus status) {
        this.code = code;
        this.title = title;
        this.active = active;
        this.durationMinutes = durationMinutes;
        this.graceDays = graceDays;
        this.limit = limit;
        this.ledgerCode = ledgerCode;
        this.ownerId = ownerId;
        this.currency = currency;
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

    public boolean isActive() {
        return active;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getCurrency() {
        return currency;
    }

    public AdaptiveAttestationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveAttestationDigestStatus status) {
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

    public boolean canMoveTo(AdaptiveAttestationDigestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AdaptiveAttestationDigestStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == AdaptiveAttestationDigestStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveAttestationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive attestation digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedTotal() {
        return Math.round(((double) durationMinutes - (double) limit) * 100.0) / 100.0;
    }

    public AdaptiveAttestationDigest copy() {
        return new AdaptiveAttestationDigest(
                code,
                title,
                active,
                durationMinutes,
                graceDays,
                limit,
                ledgerCode,
                ownerId,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}

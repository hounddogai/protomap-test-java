package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.text.Text;

/** One strict attestation quota, with what the planners need to act on it. */
public final class StrictAttestationQuota {
    private final String code;
    private final String title;
    private int startsAt;
    private final String contactEmail;
    private final String region;
    private final double fxRate;
    private StrictAttestationQuotaStatus status;

    public StrictAttestationQuota(
            String code,
            String title,
            int startsAt,
            String contactEmail,
            String region,
            double fxRate,
            StrictAttestationQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.contactEmail = contactEmail;
        this.region = region;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getRegion() {
        return region;
    }

    public double getFxRate() {
        return fxRate;
    }

    public StrictAttestationQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAttestationQuotaStatus status) {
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

    public boolean canMoveTo(StrictAttestationQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == StrictAttestationQuotaStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == StrictAttestationQuotaStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(StrictAttestationQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict attestation quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "strict attestation quota", code);
    }

    public double adjustedVolume() {
        return Math.round((fxRate - (double) startsAt) * 100.0) / 100.0;
    }

    public StrictAttestationQuota copy() {
        return new StrictAttestationQuota(code, title, startsAt, contactEmail, region, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}

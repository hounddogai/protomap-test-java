package com.acme.finance.revrec.contract.profile;

import com.acme.finance.kit.text.Text;

/** One global contract quota, with what the planners need to act on it. */
public final class GlobalContractQuota {
    private final String code;
    private final String label;
    private final boolean approved;
    private final String country;
    private final int bookingDate;
    private int version;
    private final String timezone;
    private final String reviewer;
    private GlobalContractQuotaStatus status;

    public GlobalContractQuota(
            String code,
            String label,
            boolean approved,
            String country,
            int bookingDate,
            int version,
            String timezone,
            String reviewer,
            GlobalContractQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.country = country;
        this.bookingDate = bookingDate;
        this.version = version;
        this.timezone = timezone;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCountry() {
        return country;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getReviewer() {
        return reviewer;
    }

    public GlobalContractQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalContractQuotaStatus status) {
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

    public boolean canMoveTo(GlobalContractQuotaStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == GlobalContractQuotaStatus.REVOKED || next == GlobalContractQuotaStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == GlobalContractQuotaStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalContractQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global contract quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "global contract quota", code);
    }

    public double projectedExposure() {
        return Math.round(((double) bookingDate + (double) version) * 100.0) / 100.0;
    }

    public GlobalContractQuota copy() {
        return new GlobalContractQuota(
                code,
                label,
                approved,
                country,
                bookingDate,
                version,
                timezone,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

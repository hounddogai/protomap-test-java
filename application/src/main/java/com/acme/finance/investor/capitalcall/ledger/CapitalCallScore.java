package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.text.Text;

/** The record of a capital call score and its current status. */
public final class CapitalCallScore {
    private String code;
    private final String title;
    private final String timezone;
    private final double threshold;
    private final boolean approved;
    private final String description;
    private final String unit;
    private final boolean active;
    private int expiresAt;
    private final String checksum;
    private final String fiscalPeriod;
    private CapitalCallScoreStatus status;

    public CapitalCallScore(
            String code,
            String title,
            String timezone,
            double threshold,
            boolean approved,
            String description,
            String unit,
            boolean active,
            int expiresAt,
            String checksum,
            String fiscalPeriod,
            CapitalCallScoreStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.threshold = threshold;
        this.approved = approved;
        this.description = description;
        this.unit = unit;
        this.active = active;
        this.expiresAt = expiresAt;
        this.checksum = checksum;
        this.fiscalPeriod = fiscalPeriod;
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

    public String getTimezone() {
        return timezone;
    }

    public double getThreshold() {
        return threshold;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getDescription() {
        return description;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isActive() {
        return active;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public CapitalCallScoreStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallScoreStatus status) {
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

    public boolean canMoveTo(CapitalCallScoreStatus next) {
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == CapitalCallScoreStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "capital call score", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) expiresAt + threshold) * 100.0) / 100.0;
    }

    public CapitalCallScore copy() {
        return new CapitalCallScore(
                code,
                title,
                timezone,
                threshold,
                approved,
                description,
                unit,
                active,
                expiresAt,
                checksum,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}

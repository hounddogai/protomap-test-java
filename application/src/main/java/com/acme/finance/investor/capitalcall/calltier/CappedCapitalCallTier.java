package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.kit.text.Text;

/** A capped capital call tier as the capital call team keeps it. */
public final class CappedCapitalCallTier {
    private final String code;
    private String name;
    private int expiresAt;
    private final int batchSize;
    private final String country;
    private String timezone;
    private double discount;
    private final String externalRef;
    private CappedCapitalCallTierStatus status;

    public CappedCapitalCallTier(
            String code,
            String name,
            int expiresAt,
            int batchSize,
            String country,
            String timezone,
            double discount,
            String externalRef,
            CappedCapitalCallTierStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.batchSize = batchSize;
        this.country = country;
        this.timezone = timezone;
        this.discount = discount;
        this.externalRef = externalRef;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCountry() {
        return country;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public CappedCapitalCallTierStatus getStatus() {
        return status;
    }

    public void setStatus(CappedCapitalCallTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedCapitalCallTierStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CappedCapitalCallTierStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == CappedCapitalCallTierStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedCapitalCallTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped capital call tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netTotal() {
        return Math.round((double) batchSize * (double) expiresAt * 100.0) / 100.0;
    }

    public CappedCapitalCallTier copy() {
        return new CappedCapitalCallTier(
                code,
                name,
                expiresAt,
                batchSize,
                country,
                timezone,
                discount,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}

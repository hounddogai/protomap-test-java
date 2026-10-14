package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal allocation exception and its current status. */
public final class SeasonalAllocationException {
    private String code;
    private String name;
    private String glAccount;
    private String country;
    private final String checksum;
    private final String currency;
    private final String description;
    private final String category;
    private int updatedAt;
    private SeasonalAllocationExceptionStatus status;

    public SeasonalAllocationException(
            String code,
            String name,
            String glAccount,
            String country,
            String checksum,
            String currency,
            String description,
            String category,
            int updatedAt,
            SeasonalAllocationExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.country = country;
        this.checksum = checksum;
        this.currency = currency;
        this.description = description;
        this.category = category;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getCurrency() {
        return currency;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public SeasonalAllocationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalAllocationExceptionStatus status) {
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

    public boolean canMoveTo(SeasonalAllocationExceptionStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == SeasonalAllocationExceptionStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalAllocationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal allocation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "seasonal allocation exception", code);
    }

    public double measuredValue() {
        return (double) updatedAt;
    }

    public SeasonalAllocationException copy() {
        return new SeasonalAllocationException(
                code,
                name,
                glAccount,
                country,
                checksum,
                currency,
                description,
                category,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
